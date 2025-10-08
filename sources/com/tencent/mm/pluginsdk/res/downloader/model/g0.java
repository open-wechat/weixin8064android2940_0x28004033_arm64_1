package com.tencent.mm.pluginsdk.res.downloader.model;

/* loaded from: classes8.dex */
public class g0 implements Runnable {
    public g0(h0 h0Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0018  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r5 = this;
            rg0.m r0 = rg0.j1.b()
            boolean r0 = r0.m()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L18
            rg0.j1.b()
            boolean r0 = rg0.m.s()
            if (r0 == 0) goto L16
            goto L18
        L16:
            r0 = r1
            goto L19
        L18:
            r0 = r2
        L19:
            java.lang.String r3 = "MicroMsg.PostTaskCheckResume"
            if (r0 != 0) goto L25
            r0 = 0
            java.lang.String r1 = "try resumeAllAndEvictExpired but account not ready"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r0)
            return
        L25:
            com.tencent.mm.pluginsdk.res.downloader.model.l0 r0 = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a     // Catch: com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L36 android.database.sqlite.SQLiteDatabaseCorruptException -> L38
            int r4 = vn.p1.a()     // Catch: com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L36 android.database.sqlite.SQLiteDatabaseCorruptException -> L38
            if (r4 == 0) goto L31
            if (r4 == r1) goto L32
            r1 = 2
            goto L32
        L31:
            r1 = r2
        L32:
            r0.f(r1)     // Catch: com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L36 android.database.sqlite.SQLiteDatabaseCorruptException -> L38
            goto L40
        L36:
            r0 = move-exception
            goto L39
        L38:
            r0 = move-exception
        L39:
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r2 = "resumeAllAndEvictExpired"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r2, r1)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.model.g0.run():void");
    }
}
