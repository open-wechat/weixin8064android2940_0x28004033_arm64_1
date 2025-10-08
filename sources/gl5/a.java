package gl5;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.io.UnsupportedEncodingException;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public abstract class a {
    public static int a(int i16, boolean z16) {
        return kl5.a.c(i16) + 1;
    }

    public static int b(int i16, g gVar) {
        if (gVar == null) {
            return 0;
        }
        return kl5.a.c(i16) + kl5.a.a(gVar.f181696a.length) + gVar.f181696a.length;
    }

    public static int c(int i16, double d16) {
        return kl5.a.c(i16) + 8;
    }

    public static int d(int i16, float f16) {
        return kl5.a.c(i16) + 4;
    }

    public static int e(int i16, int i17) {
        return i17 >= 0 ? kl5.a.c(i16) + kl5.a.a(i17) : kl5.a.c(i16) + 10;
    }

    public static int f(int i16, int i17) {
        return e(i16, i17);
    }

    public static int g(int i16, int i17, LinkedList linkedList) {
        int iJ;
        int i18 = 0;
        if (linkedList == null) {
            return 0;
        }
        switch (i17) {
            case 1:
                iJ = 0;
                while (i18 < linkedList.size()) {
                    iJ += j(i16, (String) linkedList.get(i18));
                    i18++;
                }
                break;
            case 2:
                iJ = 0;
                while (i18 < linkedList.size()) {
                    iJ += e(i16, ((Integer) linkedList.get(i18)).intValue());
                    i18++;
                }
                break;
            case 3:
                iJ = 0;
                while (i18 < linkedList.size()) {
                    iJ += h(i16, ((Long) linkedList.get(i18)).longValue());
                    i18++;
                }
                break;
            case 4:
                iJ = 0;
                while (i18 < linkedList.size()) {
                    iJ += c(i16, ((Double) linkedList.get(i18)).doubleValue());
                    i18++;
                }
                break;
            case 5:
                iJ = 0;
                while (i18 < linkedList.size()) {
                    iJ += d(i16, ((Float) linkedList.get(i18)).floatValue());
                    i18++;
                }
                break;
            case 6:
                iJ = 0;
                while (i18 < linkedList.size()) {
                    iJ += b(i16, (g) linkedList.get(i18));
                    i18++;
                }
                break;
            case 7:
                iJ = 0;
                while (i18 < linkedList.size()) {
                    iJ += a(i16, ((Boolean) linkedList.get(i18)).booleanValue());
                    i18++;
                }
                break;
            case 8:
                iJ = 0;
                while (i18 < linkedList.size()) {
                    iJ += i(i16, ((f) linkedList.get(i18)).computeSize());
                    i18++;
                }
                break;
            default:
                throw new IllegalArgumentException("The data type was not found, the id used was " + i17);
        }
        return iJ;
    }

    public static int h(int i16, long j16) {
        return kl5.a.c(i16) + kl5.a.b(j16);
    }

    public static int i(int i16, int i17) {
        return kl5.a.c(i16) + kl5.a.a(i17) + i17;
    }

    public static int j(int i16, String str) {
        if (str == null) {
            return 0;
        }
        try {
            byte[] bytes = str.getBytes(rv.f32703b);
            return kl5.a.c(i16) + kl5.a.a(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new IllegalStateException("UTF-8 not supported.");
        }
    }

    public static int k(int i16, int i17, LinkedList linkedList) {
        int iA;
        int iC;
        int i18 = 0;
        if (linkedList == null) {
            return 0;
        }
        if (i17 != 2) {
            if (i17 != 3) {
                throw new IllegalArgumentException("The data type was not found, the id used was " + i17);
            }
            if (linkedList.size() <= 0) {
                return 0;
            }
            int iB = 0;
            while (i18 < linkedList.size()) {
                iB += kl5.a.b(((Long) linkedList.get(i18)).longValue());
                i18++;
            }
            iA = iB + kl5.a.a(iB);
            iC = kl5.a.c(i16);
        } else {
            if (linkedList.size() <= 0) {
                return 0;
            }
            int iA2 = 0;
            while (i18 < linkedList.size()) {
                iA2 += kl5.a.a(((Integer) linkedList.get(i18)).intValue());
                i18++;
            }
            iA = iA2 + kl5.a.a(iA2);
            iC = kl5.a.c(i16);
        }
        return iA + iC;
    }

    public static int l(int i16, LinkedList linkedList) {
        int iA;
        int i17 = 0;
        if (linkedList == null) {
            return 0;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                throw new IllegalArgumentException("The data type was not found, the id used was " + i16);
            }
            if (linkedList.size() <= 0) {
                return 0;
            }
            iA = 0;
            while (i17 < linkedList.size()) {
                iA += kl5.a.b(((Long) linkedList.get(i17)).longValue());
                i17++;
            }
        } else {
            if (linkedList.size() <= 0) {
                return 0;
            }
            iA = 0;
            while (i17 < linkedList.size()) {
                iA += kl5.a.a(((Integer) linkedList.get(i17)).intValue());
                i17++;
            }
        }
        return iA;
    }
}
