package com.tencent.mm.platformtools;

import java.util.HashMap;

/* loaded from: classes.dex */
public class SpellMap {
    static {
        new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(char r7) throws java.io.UnsupportedEncodingException {
        /*
            r0 = 128(0x80, float:1.8E-43)
            r1 = 2
            r2 = 0
            if (r7 > r0) goto L8
            r0 = r7
            goto L33
        L8:
            java.lang.String r0 = java.lang.String.valueOf(r7)     // Catch: java.io.UnsupportedEncodingException -> L32
            java.lang.String r3 = "GBK"
            byte[] r0 = r0.getBytes(r3)     // Catch: java.io.UnsupportedEncodingException -> L32
            if (r0 == 0) goto L32
            int r3 = r0.length
            if (r3 > r1) goto L32
            int r3 = r0.length
            if (r3 > 0) goto L1b
            goto L32
        L1b:
            int r3 = r0.length
            r4 = 1
            if (r3 != r4) goto L22
            r0 = r0[r2]
            goto L33
        L22:
            int r3 = r0.length
            if (r3 != r1) goto L32
            r3 = r0[r2]
            int r3 = r3 + 256
            int r3 = r3 << 16
            r0 = r0[r4]
            int r0 = r0 + 256
            int r3 = r3 + r0
            r0 = r3
            goto L33
        L32:
            r0 = r2
        L33:
            r3 = 65536(0x10000, float:9.1835E-41)
            if (r0 >= r3) goto L46
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
        L46:
            int r7 = r0 >> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            r3 = 0
            r4 = 129(0x81, float:1.81E-43)
            if (r7 < r4) goto L64
            r5 = 253(0xfd, float:3.55E-43)
            if (r7 <= r5) goto L54
            goto L64
        L54:
            r5 = 63
            if (r0 < r5) goto L64
            r6 = 254(0xfe, float:3.56E-43)
            if (r0 <= r6) goto L5d
            goto L64
        L5d:
            int r7 = r7 - r4
            int r0 = r0 - r5
            java.lang.String r7 = spellGetJni(r7, r0)
            goto L65
        L64:
            r7 = r3
        L65:
            if (r7 != 0) goto L68
            return r3
        L68:
            java.lang.String r0 = ","
            java.lang.String[] r0 = r7.split(r0)
            if (r0 == 0) goto L76
            int r3 = r0.length
            if (r3 >= r1) goto L74
            goto L76
        L74:
            r7 = r0[r2]
        L76:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.platformtools.SpellMap.a(char):java.lang.String");
    }

    public static native String spellGetJni(int i16, int i17);
}
