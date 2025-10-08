package rk;

/* loaded from: classes11.dex */
public abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(int r4, int r5, int r6) {
        /*
            java.lang.String r0 = "MicroMsg.Mix.AudioMixConfig"
            r1 = 1
            r2 = 0
            if (r4 > 0) goto L16
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            int r3 = uk.b.f373543a
            java.lang.String r3 = "sampleRate is illegal! %d"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r4)
            goto L1d
        L16:
            r3 = 44100(0xac44, float:6.1797E-41)
            if (r4 != r3) goto L1d
            r4 = r1
            goto L1e
        L1d:
            r4 = r2
        L1e:
            if (r4 != 0) goto L21
            return r2
        L21:
            r4 = 2
            if (r5 > 0) goto L34
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            int r3 = uk.b.f373543a
            java.lang.String r3 = "channels is illegal, %d"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r5)
            goto L38
        L34:
            if (r5 != r4) goto L38
            r5 = r1
            goto L39
        L38:
            r5 = r2
        L39:
            if (r5 != 0) goto L3c
            return r2
        L3c:
            if (r6 > 0) goto L4d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            int r3 = uk.b.f373543a
            java.lang.String r3 = "encode is illegal, %d"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r5)
        L4d:
            if (r6 != r4) goto L51
            r4 = r1
            goto L52
        L51:
            r4 = r2
        L52:
            if (r4 != 0) goto L55
            return r2
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rk.a.a(int, int, int):boolean");
    }

    public static boolean b(int i16) {
        return i16 == 1 || i16 == 2 || i16 == 3;
    }
}
