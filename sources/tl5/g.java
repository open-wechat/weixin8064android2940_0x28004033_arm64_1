package tl5;

import bm5.n;
import bm5.o;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import pl5.a1;
import pl5.i0;

/* loaded from: classes14.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f365730a = 0;

    static {
        n nVar = o.f17068h;
        nVar.a("\"\\");
        nVar.a("\t ,=");
    }

    public static long a(a1 a1Var) {
        String strC = a1Var.f328435i.c("Content-Length");
        if (strC != null) {
            try {
                return Long.parseLong(strC);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    public static boolean b(a1 a1Var) {
        if (a1Var.f328430d.f328657b.equals("HEAD")) {
            return false;
        }
        int i16 = a1Var.f328432f;
        return (((i16 >= 100 && i16 < 200) || i16 == 204 || i16 == 304) && a(a1Var) == -1 && !"chunked".equalsIgnoreCase(a1Var.b("Transfer-Encoding"))) ? false : true;
    }

    public static int c(String str, int i16) {
        try {
            long j16 = Long.parseLong(str);
            if (j16 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j16 < 0) {
                return 0;
            }
            return (int) j16;
        } catch (NumberFormatException unused) {
            return i16;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x030c, code lost:
    
        if (r0 == null) goto L210;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02f2 A[LOOP:9: B:205:0x02ef->B:207:0x02f2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(pl5.y r33, pl5.k0 r34, pl5.i0 r35) throws java.lang.InterruptedException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 897
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl5.g.d(pl5.y, pl5.k0, pl5.i0):void");
    }

    public static int e(String str, int i16, String str2) {
        while (i16 < str.length() && str2.indexOf(str.charAt(i16)) == -1) {
            i16++;
        }
        return i16;
    }

    public static Set f(i0 i0Var) {
        Set setEmptySet = Collections.emptySet();
        int length = i0Var.f328490a.length / 2;
        for (int i16 = 0; i16 < length; i16++) {
            if ("Vary".equalsIgnoreCase(i0Var.d(i16))) {
                String strF = i0Var.f(i16);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strF.split(",")) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }
}
