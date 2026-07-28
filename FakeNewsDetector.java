import java.util.Scanner;

public class FakeNewsDetector {1

    static Scanner sc = new Scanner(System.in);

    static String[] fakeWords = {
        "click here", "win money", "free", "urgent", "share immediately",
        "miracle", "100% true", "breaking", "secret", "shocking",
        "limited offer", "viral", "exclusive", "guaranteed", "lottery",
        "prize", "gift", "hack", "earn", "cash"
    };

    static String[] realWords = {
        "government", "university", "research", "official",
        "education", "science", "hospital", "court",
        "election", "police", "weather", "ministry",
        "news", "report", "verified", "announcement"
    };

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===============================");
            System.out.println("      FAKE NEWS DETECTOR");
            System.out.println("===============================");
            System.out.println("1. Analyze News");
            System.out.println("2. Show Fake Keywords");
            System.out.println("3. Show Real Keywords");
            System.out.println("4. Exit");
            System.out.print("Enter Choice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {

                case 1:
                    analyzeNews();
                    break;

                case 2:
                    showFakeKeywords();
                    break;

                case 3:
                    showRealKeywords();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);
    }

    static void analyzeNews() {

        System.out.println("\nEnter News Headline:");
        String news = sc.nextLine().toLowerCase();

        int fakeScore = 0;
        int realScore = 0;

        for(String word : fakeWords) {
            if(news.contains(word))
                fakeScore++;
        }

        for(String word : realWords) {
            if(news.contains(word))
                realScore++;
        }

        System.out.println("\n------ RESULT ------");

        if(fakeScore > realScore) {
            System.out.println("Prediction : FAKE NEWS");
        }
        else if(realScore > fakeScore) {
            System.out.println("Prediction : LIKELY REAL NEWS");
        }
        else {
            System.out.println("Prediction : UNCERTAIN");
        }

        System.out.println("Fake Score : " + fakeScore);
        System.out.println("Real Score : " + realScore);

        int confidence = Math.abs(fakeScore - realScore) * 20;

        if(confidence > 100)
            confidence = 100;

        System.out.println("Confidence : " + confidence + "%");

        System.out.println("-----------------------");
    }

    static void showFakeKeywords() {

        System.out.println("\nFake Keywords");

        for(int i=0;i<fakeWords.length;i++) {
            System.out.println((i+1)+". "+fakeWords[i]);
        }
    }

    static void showRealKeywords() {

        System.out.println("\nReal Keywords");

        for(int i=0;i<realWords.length;i++) {
            System.out.println((i+1)+". "+realWords[i]);
        }
    }
}