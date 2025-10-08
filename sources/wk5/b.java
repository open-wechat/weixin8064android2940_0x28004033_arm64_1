package wk5;

/* loaded from: classes10.dex */
public abstract class b extends a {
    public static final boolean c(char c16, char c17, boolean z16) {
        if (c16 == c17) {
            return true;
        }
        if (!z16) {
            return false;
        }
        char upperCase = Character.toUpperCase(c16);
        char upperCase2 = Character.toUpperCase(c17);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
