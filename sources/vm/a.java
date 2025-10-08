package vm;

/* loaded from: classes12.dex */
public abstract class a {
    public static int a(int i16, int i17) {
        switch (i16) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
                return 31;
            case 1:
                return ((i17 % 4 != 0 || i17 % 100 == 0) && i17 % 400 != 0) ? 28 : 29;
            case 3:
            case 5:
            case 8:
            case 10:
                return 30;
            default:
                throw new IllegalArgumentException("Invalid Month");
        }
    }
}
