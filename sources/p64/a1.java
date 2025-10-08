package p64;

/* loaded from: classes10.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public static final a1 f325296a = new a1();

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c1, code lost:
    
        r2.f325426a = true;
        r2.f325427b = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p64.s a() {
        /*
            r11 = this;
            java.lang.String r0 = "MicroMsg.TextStatus.TextStatusRedDotHelper"
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r1)
            iw1.e0 r1 = (iw1.e0) r1
            iw1.d0 r2 = iw1.d0.clicfg_text_state_square_reddot_and
            oy1.e r1 = (oy1.e) r1
            java.lang.String r3 = ""
            r4 = 1
            java.lang.String r1 = r1.Fa(r2, r3, r4)
            p64.s r2 = new p64.s
            r5 = 0
            r6 = 0
            r7 = 3
            r2.<init>(r5, r6, r7, r6)
            if (r1 == 0) goto L28
            boolean r6 = wk5.n0.K(r1)
            if (r6 == 0) goto L26
            goto L28
        L26:
            r6 = r5
            goto L29
        L28:
            r6 = r4
        L29:
            if (r6 != 0) goto Lc5
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lc5
            r6.<init>(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = "durations"
            org.json.JSONArray r1 = r6.optJSONArray(r1)     // Catch: java.lang.Throwable -> Lc5
            java.util.List r1 = s44.p1.b(r1)     // Catch: java.lang.Throwable -> Lc5
            r6 = r1
            java.util.LinkedList r6 = (java.util.LinkedList) r6     // Catch: java.lang.Throwable -> Lc5
            int r6 = r6.size()     // Catch: java.lang.Throwable -> Lc5
            if (r6 <= 0) goto Lc5
            long r8 = nt0.kc.c()     // Catch: java.lang.Throwable -> Lc5
            java.util.Calendar r6 = s44.r1.b(r8)     // Catch: java.lang.Throwable -> Lc5
            if (r6 == 0) goto Lc5
            r8 = 11
            int r8 = r6.get(r8)     // Catch: java.lang.Throwable -> Lc5
            r9 = 12
            int r6 = r6.get(r9)     // Catch: java.lang.Throwable -> Lc5
            int r9 = r8 * 60
            int r9 = r9 + r6
            java.lang.String r10 = "squareRedDotConfig cur h:%s, m:%s, tm:%s"
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> Lc5
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> Lc5
            r7[r5] = r8     // Catch: java.lang.Throwable -> Lc5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> Lc5
            r7[r4] = r5     // Catch: java.lang.Throwable -> Lc5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lc5
            r6 = 2
            r7[r6] = r5     // Catch: java.lang.Throwable -> Lc5
            com.tencent.mm.sdk.platformtools.m2.j(r0, r10, r7)     // Catch: java.lang.Throwable -> Lc5
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lc5
        L7b:
            boolean r5 = r1.hasNext()     // Catch: java.lang.Throwable -> Lc5
            if (r5 == 0) goto Lc5
            java.lang.Object r5 = r1.next()     // Catch: java.lang.Throwable -> Lc5
            s44.p1 r5 = (s44.p1) r5     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r6 = "squareRedDotConfig DurationData:%s"
            java.lang.Object[] r7 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> Lc5
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r7)     // Catch: java.lang.Throwable -> Lc5
            boolean r6 = r5.a(r9)     // Catch: java.lang.Throwable -> Lc5
            if (r6 == 0) goto L7b
            rg0.b0 r6 = rg0.j1.u()     // Catch: java.lang.Throwable -> Lc5
            com.tencent.mm.storage.r2 r6 = r6.d()     // Catch: java.lang.Throwable -> Lc5
            com.tencent.mm.storage.y2 r7 = com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_SQUARE_RED_DOT_TAG_STRING     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r6 = r6.v(r7, r3)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r7 = "getString(...)"
            kotlin.jvm.internal.o.f(r6, r7)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r7 = "squrered"
            java.lang.String r7 = s44.r1.c(r7, r5)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r8 = "squareRedDotConfig curtag:%s, targetTag:%s"
            java.lang.Object[] r10 = new java.lang.Object[]{r6, r7}     // Catch: java.lang.Throwable -> Lc5
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r10)     // Catch: java.lang.Throwable -> Lc5
            boolean r6 = android.text.TextUtils.equals(r6, r7)     // Catch: java.lang.Throwable -> Lc5
            if (r6 != 0) goto L7b
            r2.f325426a = r4     // Catch: java.lang.Throwable -> Lc5
            r2.f325427b = r5     // Catch: java.lang.Throwable -> Lc5
        Lc5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.a1.a():p64.s");
    }
}
