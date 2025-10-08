package ud;

/* loaded from: classes7.dex */
public abstract class r {
    public static final boolean a(int i16, int i17) {
        if (i16 > 0) {
            int i18 = i16 & 1;
            int i19 = (i16 >> i17) & 1;
            if (i18 == 1 && i19 == 1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(int i16, int i17) {
        if (i16 <= 0) {
            return false;
        }
        return (i16 & 1) == 1 && ((i16 >> i17) & 1) == 1;
    }

    public static final boolean c(int i16, int i17) {
        if (i16 <= 0) {
            return false;
        }
        return (i16 & 1) == 1 && ((i16 >> i17) & 1) == 1;
    }
}
