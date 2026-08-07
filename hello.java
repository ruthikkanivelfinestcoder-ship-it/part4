class Node {
	int data;
	Node left;
	Node right;
	Node(int data)
	{
		this.data=data;
		this.left=this.right=null;
	}
}
class BST {
	Node root;
	Node insert(Node root, int data) {
		if (root == null)
			return new Node(data);
		if (data < root.data)
			root.left = insert(root.left, data);
		else if (data > root.data)
			root.right = insert(root.right, data);
		return root;
	}
	Node delete(Node root, int data)
	{
	    if(root==null)
	    {
	        return null;
	    }
	    if(data<root.data)
	    {
	        root.left=delete(root.left,data);
	    }
	    else if(data>root.data)
	    {
	         root.right=delete(root.right,data);
	    }
	    else{
	        //1 or 0 
	        if(root.left==null)
	        {
	            return root.right;
	        }
	        else if(root.right==null)
	        {
	            return root.left;
	        }
	        else{
	            Node temp=root.right;
	            while(temp.left!=null)
	            {
	                temp=temp.left;
	            }
	            root.data=temp.data;
	            root.right=delete(root.right,temp.data);
	            
	        }
	    }
	    return root; 
	    
	}
	void inorder(Node root)
	{
		if(root==null) {
			return;
		}
		inorder(root.left);
		System.out.print(root.data+" ");
		inorder(root.right);
	}




}
public class Main {

	public static void main(String[]args)
	{
		BST obj=new BST();
		obj.root=obj.insert(obj.root,50);
        obj.root=obj.insert(obj.root,30);
        obj.root=obj.insert(obj.root,70);
        obj.root=obj.insert(obj.root,10);
		obj.inorder(obj.root);
		obj.root=obj.delete(obj.root,50);
		System.out.println();
		obj.inorder(obj.root);



	}
}