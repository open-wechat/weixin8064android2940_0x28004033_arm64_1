package f9;

import j9.p;
import java.util.regex.Pattern;

/* loaded from: classes15.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f227391c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: a, reason: collision with root package name */
    public final p f227392a = new p();

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f227393b = new StringBuilder();

    public static String a(p pVar, StringBuilder sb6) {
        boolean z16 = false;
        sb6.setLength(0);
        int i16 = pVar.f278622b;
        int i17 = pVar.f278623c;
        while (i16 < i17 && !z16) {
            char c16 = (char) pVar.f278621a[i16];
            if ((c16 < 'A' || c16 > 'Z') && ((c16 < 'a' || c16 > 'z') && !((c16 >= '0' && c16 <= '9') || c16 == '#' || c16 == '-' || c16 == '.' || c16 == '_'))) {
                z16 = true;
            } else {
                i16++;
                sb6.append(c16);
            }
        }
        pVar.x(i16 - pVar.f278622b);
        return sb6.toString();
    }

    public static String b(p pVar, StringBuilder sb6) {
        c(pVar);
        if (pVar.f278623c - pVar.f278622b == 0) {
            return null;
        }
        String strA = a(pVar, sb6);
        if (!"".equals(strA)) {
            return strA;
        }
        return "" + ((char) pVar.m());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(j9.p r8) {
        /*
            r0 = 1
        L1:
            r1 = r0
        L2:
            int r2 = r8.f278623c
            int r3 = r8.f278622b
            int r2 = r2 - r3
            if (r2 <= 0) goto L69
            if (r1 == 0) goto L69
            byte[] r1 = r8.f278621a
            r1 = r1[r3]
            char r1 = (char) r1
            r2 = 9
            r3 = 0
            if (r1 == r2) goto L27
            r2 = 10
            if (r1 == r2) goto L27
            r2 = 12
            if (r1 == r2) goto L27
            r2 = 13
            if (r1 == r2) goto L27
            r2 = 32
            if (r1 == r2) goto L27
            r1 = r3
            goto L2b
        L27:
            r8.x(r0)
            r1 = r0
        L2b:
            if (r1 != 0) goto L1
            int r1 = r8.f278622b
            int r2 = r8.f278623c
            byte[] r4 = r8.f278621a
            int r5 = r1 + 2
            if (r5 > r2) goto L63
            int r5 = r1 + 1
            r1 = r4[r1]
            r6 = 47
            if (r1 != r6) goto L63
            int r1 = r5 + 1
            r5 = r4[r5]
            r7 = 42
            if (r5 != r7) goto L63
        L47:
            int r5 = r1 + 1
            if (r5 >= r2) goto L5b
            r1 = r4[r1]
            char r1 = (char) r1
            if (r1 != r7) goto L59
            r1 = r4[r5]
            char r1 = (char) r1
            if (r1 != r6) goto L59
            int r2 = r5 + 1
            r1 = r2
            goto L47
        L59:
            r1 = r5
            goto L47
        L5b:
            int r1 = r8.f278622b
            int r2 = r2 - r1
            r8.x(r2)
            r1 = r0
            goto L64
        L63:
            r1 = r3
        L64:
            if (r1 == 0) goto L67
            goto L1
        L67:
            r1 = r3
            goto L2
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.a.c(j9.p):void");
    }
}
