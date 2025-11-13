import java.util.Scanner;

class Question {
    String question, option1, option2, option3, option4, answer;

    Question(String q, String o1, String o2, String o3, String o4, String ans) {
        question = q;
        option1 = o1;
        option2 = o2;
        option3 = o3;
        option4 = o4;
        answer = ans;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;

        Question[] questions = {
            new Question("What is the capital of India?", "A) Delhi", "B) Mumbai", "C) Chennai", "D) Kolkata", "A"),
            new Question("Which language is platform independent?", "A) C", "B) C++", "C) Java", "D) Python", "C"),
            new Question("Who developed Java?", "A) James Gosling", "B) Bjarne Stroustrup", "C) Dennis Ritchie", "D) Guido van Rossum", "A")
        };

        System.out.println("Welcome to the Quiz App!\n");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("Q" + (i + 1) + ". " + questions[i].question);
            System.out.println(questions[i].option1);
            System.out.println(questions[i].option2);
            System.out.println(questions[i].option3);
            System.out.println(questions[i].option4);
            System.out.print("Enter your answer (A/B/C/D): ");
            String ans = sc.next().toUpperCase();

            if (ans.equals(questions[i].answer)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + questions[i].answer + "\n");
            }
        }

        System.out.println("🎯 Your final score: " + score + "/" + questions.length);
        sc.close();
    }
}
