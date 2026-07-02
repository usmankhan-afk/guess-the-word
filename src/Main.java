import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String filepath="src/words.txt";
        ArrayList<String> words = new ArrayList<>();
        try(BufferedReader r= new BufferedReader(new FileReader(filepath))){
            String line;
            while((line=r.readLine()) != null){
                words.add(line.trim());

            }


        }
        catch (FileNotFoundException e){
            System.out.println("could not find");
        }
        catch (IOException e){
            System.out.println("system error");
        }

        Random r =new Random();
        String w= words.get(r.nextInt(words.size()));
        System.out.println(w);



        Scanner s = new Scanner(System.in);
        ArrayList<Character> word = new ArrayList<>();
        int WG = 0;
        for (int i = 0; i < w.length(); i++) {
            word.add('_');
        }

     while(WG < 6) {
         System.out.println(hagman(WG));


         System.out.print("word:");
         for (char c : word) {
             System.out.print(c + " ");

         }
         System.out.println("guess the letter");
         char guess = s.next().toLowerCase().charAt(0);

         if (w.indexOf(guess) >= 0) {
             System.out.println("correct guess");
             for (int i = 0; i < w.length(); i++) {
                 if (w.charAt(i) == guess) {
                     word.set(i, guess);




                 }
             }
             if(!word.contains('_')) {

                 System.out.println("you win");
                 break;
             }

         } else {
             WG++;
             System.out.println("retry");
             System.out.println("your retarded");
         }
     }
     }












        static String hagman(int wrongguess) {
            return switch (wrongguess) {
                case 0 -> """
                        
                        
                        
                        """;
                case 1 -> """
                        one worng
                        ffs
                        chii
                        """;
                case 2 -> """
                        two worng
                        ffs
                        chii
                        """;
                case 3 -> """
                        three worng
                        ffs
                        chii
                        """;
                case 4 -> """
                        four worng
                        ffs
                        chii
                        """;
                case 5 -> """
                        five worng
                        ffs
                        chii
                        """;
                default -> "WW";


            };

        }




        }


