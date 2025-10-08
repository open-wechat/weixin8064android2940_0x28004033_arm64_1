package jy2;

/* loaded from: classes11.dex */
public final class b implements e {

    /* renamed from: a */
    public String f284688a = null;

    public b(a aVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0065 A[Catch: all -> 0x0086, TryCatch #3 {, blocks: (B:61:0x001f, B:77:0x0038, B:82:0x0054, B:83:0x0065, B:85:0x006b, B:86:0x006f, B:79:0x003e), top: B:98:0x001f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x006b A[Catch: all -> 0x0086, TryCatch #3 {, blocks: (B:61:0x001f, B:77:0x0038, B:82:0x0054, B:83:0x0065, B:85:0x006b, B:86:0x006f, B:79:0x003e), top: B:98:0x001f, inners: #0 }] */
    @Override // jy2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.mm.sdk.platformtools.l8 r9) {
        /*
            r8 = this;
            java.lang.String r0 = r8.f284688a
            if (r0 != 0) goto L18
            java.util.Map r0 = vn.t.c()     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L18
            java.lang.String r1 = "Hardware"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L15
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L15
            r8.f284688a = r0     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r0 = 0
            r8.f284688a = r0
        L18:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "art_version"
            java.lang.Integer[] r2 = com.tencent.mm.sdk.platformtools.e.f182038a
            monitor-enter(r2)
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L86
            r4 = 0
            int r5 = android.os.Build.VERSION.PREVIEW_SDK_INT     // Catch: java.lang.Throwable -> L25
            goto L26
        L25:
            r5 = r4
        L26:
            r6 = 29
            r7 = 1
            if (r3 < r6) goto L2c
            goto L36
        L2c:
            if (r5 <= 0) goto L30
            r5 = r7
            goto L31
        L30:
            r5 = r4
        L31:
            int r3 = r3 + r5
            if (r3 < r6) goto L35
            goto L36
        L35:
            r7 = r4
        L36:
            if (r7 == 0) goto L65
            java.lang.Integer[] r3 = com.tencent.mm.sdk.platformtools.e.f182038a     // Catch: java.lang.Throwable -> L86
            r5 = r3[r4]     // Catch: java.lang.Throwable -> L86
            if (r5 != 0) goto L65
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = "com.google.android.art"
            r6 = 1073741824(0x40000000, float:2.0)
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r5, r6)     // Catch: java.lang.Throwable -> L53
            int r0 = r0.versionCode     // Catch: java.lang.Throwable -> L53
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L53
            r3[r4] = r0     // Catch: java.lang.Throwable -> L53
            goto L65
        L53:
            r0 = move-exception
            java.lang.String r3 = "MicroMsg.AndroidVersion"
            java.lang.String r5 = "Fail to call getARTVersion()"
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L86
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r5, r6)     // Catch: java.lang.Throwable -> L86
            java.lang.Integer[] r0 = com.tencent.mm.sdk.platformtools.e.f182038a     // Catch: java.lang.Throwable -> L86
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L86
            r0[r4] = r3     // Catch: java.lang.Throwable -> L86
        L65:
            java.lang.Integer[] r0 = com.tencent.mm.sdk.platformtools.e.f182038a     // Catch: java.lang.Throwable -> L86
            r0 = r0[r4]     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L6f
            int r4 = r0.intValue()     // Catch: java.lang.Throwable -> L86
        L6f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L86
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r9.a(r1, r0)
            java.lang.String r0 = "cpu_model"
            java.lang.String r1 = r8.f284688a
            r9.a(r0, r1)
            java.lang.String r0 = "fingerprint"
            java.lang.String r1 = android.os.Build.FINGERPRINT
            r9.a(r0, r1)
            return
        L86:
            r9 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L86
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jy2.b.a(com.tencent.mm.sdk.platformtools.l8):void");
    }
}
