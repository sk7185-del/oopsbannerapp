import java.util.Random;
class aka{
  public static void main(String agrs[]){
    Random rand = new Random();
    int newnum = 0;
    while(newnum!=5){
      newnum = rand.nextInt(11);
      System.out.println(newnum);
    }
  }
}