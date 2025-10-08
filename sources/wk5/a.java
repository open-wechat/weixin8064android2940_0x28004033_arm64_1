package wk5;

/* loaded from: classes8.dex */
public abstract class a {
    public static final int a(int i16) {
        boolean z16 = false;
        if (2 <= i16 && i16 < 37) {
            z16 = true;
        }
        if (z16) {
            return i16;
        }
        throw new IllegalArgumentException("radix " + i16 + " was not in valid range " + new ji5.k(2, 36));
    }

    public static final boolean b(char c16) {
        return Character.isWhitespace(c16) || Character.isSpaceChar(c16);
    }
}
