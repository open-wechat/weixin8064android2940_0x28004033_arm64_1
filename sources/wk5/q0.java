package wk5;

import com.tencent.wcdb.core.Database;
import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes6.dex */
public abstract class q0 {
    public static final int a(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        oh5.u uVarB = b(str, 10);
        if (uVarB != null) {
            return uVarB.f319922d;
        }
        h0.f(str);
        throw null;
    }

    public static final oh5.u b(String str, int i16) {
        int i17;
        int i18;
        kotlin.jvm.internal.o.g(str, "<this>");
        a.a(i16);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i19 = 0;
        char cCharAt = str.charAt(0);
        if (kotlin.jvm.internal.o.i(cCharAt, 48) < 0) {
            i17 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i17 = 0;
        }
        int i26 = 119304647;
        int i27 = 119304647;
        while (i17 < length) {
            int iDigit = Character.digit((int) str.charAt(i17), i16);
            if (iDigit < 0) {
                return null;
            }
            int i28 = i19 ^ Integer.MIN_VALUE;
            if (Integer.compare(i28, i27 ^ Integer.MIN_VALUE) > 0) {
                if (i27 == i26) {
                    i18 = i17;
                    i27 = (int) (((-1) & KeyboardMap.kValueMask) / (i16 & KeyboardMap.kValueMask));
                    if (Integer.compare(i28, i27 ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            i18 = i17;
            int i29 = i19 * i16;
            int i36 = i29 + iDigit;
            if (Integer.compare(i36 ^ Integer.MIN_VALUE, i29 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i17 = i18 + 1;
            i19 = i36;
            i26 = 119304647;
        }
        return new oh5.u(i19);
    }

    public static final long c(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        oh5.x xVarD = d(str, 10);
        if (xVarD != null) {
            return xVarD.f319926d;
        }
        h0.f(str);
        throw null;
    }

    public static final oh5.x d(String str, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(str, "<this>");
        a.a(i16);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (kotlin.jvm.internal.o.i(cCharAt, 48) >= 0) {
            i17 = 0;
        } else {
            if (length == 1 || cCharAt != '+') {
                return null;
            }
            i17 = 1;
        }
        long j16 = i16;
        long j17 = 0;
        long j18 = 0;
        long j19 = 512409557603043100L;
        while (i17 < length) {
            int iDigit = Character.digit((int) str.charAt(i17), i16);
            if (iDigit < 0) {
                return null;
            }
            int i18 = i17;
            long j26 = j18 ^ Long.MIN_VALUE;
            long j27 = j16;
            if (Long.compare(j26, j19 ^ Long.MIN_VALUE) > 0) {
                if (j19 == 512409557603043100L) {
                    if (j27 < j17) {
                        j19 = Database.DictDefaultMatchValue < (j27 ^ Long.MIN_VALUE) ? j17 : 1L;
                    } else {
                        long j28 = (Database.DictDefaultMatchValue / j27) << 1;
                        j19 = j28 + ((((-1) - (j28 * j27)) ^ Long.MIN_VALUE) < (j27 ^ Long.MIN_VALUE) ? 0 : 1);
                    }
                    if (Long.compare(j26, j19 ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long j29 = j18 * j27;
            long j36 = (iDigit & KeyboardMap.kValueMask) + j29;
            if (Long.compare(j36 ^ Long.MIN_VALUE, j29 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            j18 = j36;
            i17 = i18 + 1;
            j16 = j27;
            j17 = 0;
        }
        return new oh5.x(j18);
    }
}
