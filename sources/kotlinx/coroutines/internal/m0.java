package kotlinx.coroutines.internal;

/* loaded from: classes12.dex */
public abstract class m0 {
    public static final long a(String str, long j16, long j17, long j18) {
        String property;
        int i16 = n0.f293160a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j16;
        }
        Long lH = wk5.h0.h(property);
        if (lH == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lH.longValue();
        if (j17 <= jLongValue && jLongValue <= j18) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j17 + ".." + j18 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int b(String str, int i16, int i17, int i18, int i19, Object obj) {
        if ((i19 & 4) != 0) {
            i17 = 1;
        }
        if ((i19 & 8) != 0) {
            i18 = Integer.MAX_VALUE;
        }
        return (int) a(str, i16, i17, i18);
    }
}
