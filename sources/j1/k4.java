package j1;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public abstract class k4 {
    public static final boolean a(int[] iArr, int i16) {
        return (iArr[(i16 * 5) + 1] & 67108864) != 0;
    }

    public static final int b(int[] iArr, int i16) {
        return iArr[(i16 * 5) + 3];
    }

    public static final boolean c(int[] iArr, int i16) {
        return (iArr[(i16 * 5) + 1] & 268435456) != 0;
    }

    public static final boolean d(int[] iArr, int i16) {
        return (iArr[(i16 * 5) + 1] & 1073741824) != 0;
    }

    public static final int e(ArrayList arrayList, int i16, int i17) {
        int iK = k(arrayList, i16, i17);
        return iK >= 0 ? iK : -(iK + 1);
    }

    public static final int f(int[] iArr, int i16) {
        return iArr[(i16 * 5) + 1] & 67108863;
    }

    public static final int g(int[] iArr, int i16) {
        int i17 = i16 * 5;
        return iArr[i17 + 4] + j(iArr[i17 + 1] >> 28);
    }

    public static final void h(int[] iArr, int i16, int i17) {
        if (!(i17 >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        iArr[(i16 * 5) + 3] = i17;
    }

    public static final void i(int[] iArr, int i16, int i17) {
        if (!(i17 >= 0 && i17 < 67108863)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i18 = (i16 * 5) + 1;
        iArr[i18] = i17 | (iArr[i18] & (-67108864));
    }

    public static final int j(int i16) {
        switch (i16) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final int k(ArrayList arrayList, int i16, int i17) {
        int size = arrayList.size() - 1;
        int i18 = 0;
        while (i18 <= size) {
            int i19 = (i18 + size) >>> 1;
            int i26 = ((d) arrayList.get(i19)).f275579a;
            if (i26 < 0) {
                i26 += i17;
            }
            int i27 = kotlin.jvm.internal.o.i(i26, i16);
            if (i27 < 0) {
                i18 = i19 + 1;
            } else {
                if (i27 <= 0) {
                    return i19;
                }
                size = i19 - 1;
            }
        }
        return -(i18 + 1);
    }
}
