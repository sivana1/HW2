package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] collArr;
	private int numItems;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	public NaiveInventory() {
		// TODO: implement
		collArr = new Collectible[INITIAL_CAPACITY];
		numItems = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		// TODO: implement
		if(numItems == collArr.length){
			Collectible[] newCollArr = new Collectible[collArr.length * 2];
			for(int i = 0; i < collArr.length; i++){
				newCollArr[i] = collArr[i];
			}
			collArr = newCollArr;
		}
		collArr[numItems] = collectible;
		numItems++;
	}

	@Override
	public float getTotalWeight() {
		// TODO: implement
		float totalWeight = 0.f;
		for (int i = 0; i < numItems; i++) {
			totalWeight += collArr[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		// TODO: implement
		return numItems;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		// TODO: implement
		return collArr;
	}
}
