package com.tencent.mm.pluginsdk.res.downloader.model;

/* loaded from: classes8.dex */
public class h0 implements Runnable {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r7 = this;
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
            if (r0 != 0) goto L1c
            return
        L1c:
            int r0 = vn.p1.a()
            if (r0 == 0) goto L26
            if (r0 == r1) goto L27
            r1 = 2
            goto L27
        L26:
            r1 = r2
        L27:
            if (r1 != 0) goto L2a
            return
        L2a:
            long r0 = com.tencent.mm.sdk.platformtools.x8.i1()
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_RES_DOWNLOADER_CHECK_RESUME_INTERVAL_LONG
            r4 = 0
            java.lang.Object r2 = r2.m(r3, r4)
            java.lang.Long r2 = (java.lang.Long) r2
            r5 = 0
            long r5 = com.tencent.mm.sdk.platformtools.x8.k1(r2, r5)
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 >= 0) goto L70
            r5 = 7200(0x1c20, double:3.5573E-320)
            long r0 = r0 + r5
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.x(r3, r0)
            java.lang.String r0 = "MicroMsg.PostTaskCheckResume"
            java.lang.String r1 = "doCheckResume"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)
            com.tencent.mm.pluginsdk.res.downloader.model.l0 r0 = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a
            com.tencent.mm.sdk.platformtools.q3 r0 = r0.b()
            com.tencent.mm.pluginsdk.res.downloader.model.g0 r1 = new com.tencent.mm.pluginsdk.res.downloader.model.g0
            r1.<init>(r7)
            r0.postToWorker(r1)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.model.h0.run():void");
    }
}
