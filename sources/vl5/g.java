package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final bm5.o f384471a = bm5.o.f17068h.a("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f384472b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f384473c = new String[64];

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f384474d = new String[256];

    static {
        int i16 = 0;
        int i17 = 0;
        while (true) {
            String[] strArr = f384474d;
            if (i17 >= strArr.length) {
                break;
            }
            strArr[i17] = ql5.e.j("%8s", Integer.toBinaryString(i17)).replace(' ', '0');
            i17++;
        }
        String[] strArr2 = f384473c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i18 = iArr[0];
        strArr2[i18 | 8] = strArr2[i18] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i19 = 0; i19 < 3; i19++) {
            int i26 = iArr2[i19];
            int i27 = iArr[0];
            String[] strArr3 = f384473c;
            int i28 = i27 | i26;
            strArr3[i28] = strArr3[i27] + '|' + strArr3[i26];
            strArr3[i28 | 8] = strArr3[i27] + '|' + strArr3[i26] + "|PADDED";
        }
        while (true) {
            String[] strArr4 = f384473c;
            if (i16 >= strArr4.length) {
                return;
            }
            if (strArr4[i16] == null) {
                strArr4[i16] = f384474d[i16];
            }
            i16++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(boolean r9, int r10, int r11, byte r12, byte r13) {
        /*
            java.lang.String[] r0 = vl5.g.f384472b
            int r1 = r0.length
            if (r12 >= r1) goto L8
            r0 = r0[r12]
            goto L16
        L8:
            java.lang.Byte r0 = java.lang.Byte.valueOf(r12)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "0x%02x"
            java.lang.String r0 = ql5.e.j(r1, r0)
        L16:
            r1 = 5
            r2 = 1
            r3 = 3
            r4 = 2
            r5 = 4
            if (r13 != 0) goto L20
            java.lang.String r12 = ""
            goto L66
        L20:
            java.lang.String[] r6 = vl5.g.f384474d
            if (r12 == r4) goto L64
            if (r12 == r3) goto L64
            if (r12 == r5) goto L5c
            r7 = 6
            if (r12 == r7) goto L5c
            r7 = 7
            if (r12 == r7) goto L64
            r7 = 8
            if (r12 == r7) goto L64
            java.lang.String[] r7 = vl5.g.f384473c
            int r8 = r7.length
            if (r13 >= r8) goto L3a
            r6 = r7[r13]
            goto L3c
        L3a:
            r6 = r6[r13]
        L3c:
            if (r12 != r1) goto L4b
            r7 = r13 & 4
            if (r7 == 0) goto L4b
            java.lang.String r12 = "HEADERS"
            java.lang.String r13 = "PUSH_PROMISE"
            java.lang.String r12 = r6.replace(r12, r13)
            goto L66
        L4b:
            if (r12 != 0) goto L5a
            r12 = r13 & 32
            if (r12 == 0) goto L5a
            java.lang.String r12 = "PRIORITY"
            java.lang.String r13 = "COMPRESSED"
            java.lang.String r12 = r6.replace(r12, r13)
            goto L66
        L5a:
            r12 = r6
            goto L66
        L5c:
            if (r13 != r2) goto L61
            java.lang.String r12 = "ACK"
            goto L66
        L61:
            r12 = r6[r13]
            goto L66
        L64:
            r12 = r6[r13]
        L66:
            java.lang.Object[] r13 = new java.lang.Object[r1]
            if (r9 == 0) goto L6d
            java.lang.String r9 = "<<"
            goto L6f
        L6d:
            java.lang.String r9 = ">>"
        L6f:
            r1 = 0
            r13[r1] = r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r13[r2] = r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            r13[r4] = r9
            r13[r3] = r0
            r13[r5] = r12
            java.lang.String r9 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r9 = ql5.e.j(r9, r13)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: vl5.g.a(boolean, int, int, byte, byte):java.lang.String");
    }

    public static IOException b(String str, Object... objArr) throws IOException {
        throw new IOException(ql5.e.j(str, objArr));
    }
}
