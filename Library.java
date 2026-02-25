import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

class Book{
    String Title, Author;
    Book(String Title, String Author){
        this.Title=Title;
        this.Author=Author;
    }
    void display(){
        System.out.println("Title " +Title+ "Author " +Author);
    }
    void fileSave()throws IOException{
        FileWriter fw=new FileWriter("books.txt",true);
        fw.write(Title+"," + Author +"\n");
        fw.close();
    }
}
public class Library {
    public static void main(String args[])
    {
        ArrayList<Book> books=new ArrayList<>();
        Scanner scanner=new Scanner(System.in);
        int choice;
        System.out.println("1. Adding the book name with book");
        System.out.println("2. please, Searching the book name");
        System.out.println("3. Removing by the book");
        System.out.println("4. given code you can exit ");
        System.out.println("Sir/Ma'am, Enter your choice...");
        choice=scanner.nextInt();
        scanner.nextLine();
     try{
         switch (choice) {
              case 1:System.out.println("Enter the title of book");
               String Title=scanner.next();
                System.out.println(" the title of book is "+Title);
               System.out.println("Enter the Author name");
               String Author=scanner.next();               
               System.out.println(" the Author name is "+Author);
                    if (Title.isEmpty() || Author.isEmpty()) {
                        System.out.println("Title and Author cannot be empty!");
                        break;
                    }

                Book book = new Book(Title, Author);
                book.fileSave();
                System.out.println("Book added in books.txt file successfully!");
                break;

             case 2:System.out.println("so your seaching book name ");
                String search_bk=scanner.nextLine();
                boolean found=false;
               BufferedReader br=new BufferedReader(new FileReader("books.txt"));
                String line;
                    while ((line = br.readLine()) != null) {
                        String[] obje = line.split(",");
                        if (obje[0].equals(search_bk)) {
                            System.out.println("Found Book: Title = " + obje[0] + " | Author = " + obje[1]);
                            found = true;
                        }
                    }
                    br.close();
                if(!found)
                {
                    System.out.println("book not exicet");
                }
                break;
             case 3:System.out.println("Enter book name to removing");
                  String remove_title=scanner.nextLine();
                  books.removeIf(b->b.Title.equals(remove_title));
             System.out.println("The successfullu removing in book list...");
             break;
             case 4:System.exit(0);
             break;
            default:System.out.println("Invalid condition..");
                break;
            }
        }
            catch(IOException e)
            {
                System.out.println("File error occured");
            }
            finally{
                System.out.println("Good execution");
            }
        
    }
}
