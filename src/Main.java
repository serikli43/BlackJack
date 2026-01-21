import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    int deckCPU;
    int deckPlayer;

    public static void main(String[] args) {

        Main main = new Main();
        main.start();
main.menu();

    }

    public int getCard() {
        Random random = new Random();
        int getCard = random.nextInt(1,10);
        return getCard;
    }
    public void start() {
        deckPlayer += getCard();
        deckPlayer += getCard();
        deckCPU += getCard();
        deckCPU += getCard();
    }
    Scanner scanner = new Scanner(System.in);
    public void menu() {
        System.out.println("CPU Deck: "+deckCPU);
        System.out.println("Player Deck: "+deckPlayer);


        if (over(deckPlayer) == false) {
            System.out.println("Hit(1) or Stay(2)?");

            if(scanner.nextInt() == 1) {
                if (over(deckPlayer) == false) {hit(deckPlayer);}
            }
            if(scanner.nextInt() == 2) {
                hit(deckCPU);
            }
        }
        else {
            hit(deckCPU);
        }


    }

    public boolean over(int deck) {
        if(deckPlayer > 21) {
            System.out.println("Over!");
            return true;
        }
        return false;
    }

    public void hit(int deck) {
        deckPlayer += getCard();
        menu();
    }
}