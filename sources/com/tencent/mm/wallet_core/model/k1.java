package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes6.dex */
public final class k1 extends u2 {

    /* renamed from: i */
    public final String f200571i;

    /* renamed from: j */
    public final /* synthetic */ m1 f200572j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(m1 m1Var, String str, String str2, int i16) {
        super(i16);
        this.f200572j = m1Var;
        this.f200571i = "SELECT * FROM " + str + " WHERE " + str2 + "=?;";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0047  */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Boolean] */
    @Override // com.tencent.mm.sdk.platformtools.u2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object n(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.String r0 = "MicroMsg.WalletCacheStorage"
            r1 = 0
            r2 = 0
            com.tencent.mm.wallet_core.model.m1 r3 = r8.f200572j     // Catch: java.lang.RuntimeException -> La5
            xu4.a0 r3 = r3.f200584d     // Catch: java.lang.RuntimeException -> La5
            java.lang.String r4 = r8.f200571i     // Catch: java.lang.RuntimeException -> La5
            r5 = 1
            java.lang.String[] r6 = new java.lang.String[r5]     // Catch: java.lang.RuntimeException -> La5
            java.lang.String r7 = r9.toString()     // Catch: java.lang.RuntimeException -> La5
            r6[r1] = r7     // Catch: java.lang.RuntimeException -> La5
            r7 = 2
            android.database.Cursor r3 = r3.a(r4, r6, r7)     // Catch: java.lang.RuntimeException -> La5
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L99
            java.lang.String r6 = "GET: "
            if (r4 == 0) goto L7b
            int r4 = r3.getInt(r5)     // Catch: java.lang.Throwable -> L99
            java.lang.String r5 = r3.getString(r7)     // Catch: java.lang.Throwable -> L99
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L99
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L99
            java.lang.String r6 = r9.toString()     // Catch: java.lang.Throwable -> L99
            r7.append(r6)     // Catch: java.lang.Throwable -> L99
            java.lang.String r6 = " => "
            r7.append(r6)     // Catch: java.lang.Throwable -> L99
            r7.append(r5)     // Catch: java.lang.Throwable -> L99
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L99
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r2)     // Catch: java.lang.Throwable -> L99
            java.lang.Object r6 = com.tencent.mm.wallet_core.model.m1.f200583l     // Catch: java.lang.Throwable -> L99
            if (r5 != r6) goto L49
        L47:
            r5 = r2
            goto L77
        L49:
            switch(r4) {
                case 1: goto L61;
                case 2: goto L5c;
                case 3: goto L77;
                case 4: goto L57;
                case 5: goto L52;
                case 6: goto L4d;
                default: goto L4c;
            }
        L4c:
            goto L47
        L4d:
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L99
            goto L77
        L52:
            java.lang.Float r5 = java.lang.Float.valueOf(r5)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L99
            goto L77
        L57:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L99
            goto L77
        L5c:
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L99
            goto L77
        L61:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L99
            goto L77
        L66:
            r4 = move-exception
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L99
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.c4.c(r4)     // Catch: java.lang.Throwable -> L99
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L99
            java.lang.String r5 = "exception:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r5, r4)     // Catch: java.lang.Throwable -> L99
            goto L47
        L77:
            r3.close()     // Catch: java.lang.RuntimeException -> La5
            return r5
        L7b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L99
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L99
            java.lang.String r5 = r9.toString()     // Catch: java.lang.Throwable -> L99
            r4.append(r5)     // Catch: java.lang.Throwable -> L99
            java.lang.String r5 = " => (NOT EXIST)"
            r4.append(r5)     // Catch: java.lang.Throwable -> L99
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L99
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r2)     // Catch: java.lang.Throwable -> L99
            java.lang.Object r4 = com.tencent.mm.wallet_core.model.m1.f200583l     // Catch: java.lang.Throwable -> L99
            r3.close()     // Catch: java.lang.RuntimeException -> La5
            return r4
        L99:
            r4 = move-exception
            if (r3 == 0) goto La4
            r3.close()     // Catch: java.lang.Throwable -> La0
            goto La4
        La0:
            r3 = move-exception
            r4.addSuppressed(r3)     // Catch: java.lang.RuntimeException -> La5
        La4:
            throw r4     // Catch: java.lang.RuntimeException -> La5
        La5:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed to query UserInfo, id: "
            r4.<init>(r5)
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r3, r9, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.wallet_core.model.k1.n(java.lang.Object):java.lang.Object");
    }
}
