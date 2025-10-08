package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.thumbplayer.api.proxy.ITPPreloadProxy;

/* loaded from: classes11.dex */
public final class l implements ITPPreloadProxy.IPreloadListener {

    /* renamed from: a */
    public final /* synthetic */ String f88991a;

    /* renamed from: b */
    public final /* synthetic */ String f88992b;

    /* renamed from: c */
    public final /* synthetic */ long f88993c;

    public l(String str, String str2, long j16) {
        this.f88991a = str;
        this.f88992b = str2;
        this.f88993c = j16;
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPreloadProxy.IPreloadListener
    public void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "preloadTTPlayer  onPrepareDownloadProgressUpdate   fileId:" + this.f88991a + "   playableDurationMS:" + i16 + "  currentDownloadSizeByte\uff1a" + j16 + "   totalFileSizeByte:" + j17, null);
        com.tencent.mm.plugin.appbrand.video.player.thumb.o.f85643a.e(this.f88992b, j16);
    }

    @Override // com.tencent.thumbplayer.api.proxy.ITPPreloadProxy.IPreloadListener
    public void onPrepareError() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizVideoPreloadLogic", "preloadTTPlayer  onPrepareError  fileId:" + this.f88991a, null);
        com.tencent.mm.plugin.appbrand.video.player.thumb.o.f85643a.e(this.f88992b, 0L);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1379L, 53L, 1L, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0031 A[Catch: Exception -> 0x004e, TRY_LEAVE, TryCatch #0 {Exception -> 0x004e, blocks: (B:23:0x0024, B:30:0x0031), top: B:36:0x0024 }] */
    @Override // com.tencent.thumbplayer.api.proxy.ITPPreloadProxy.IPreloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPrepareSuccess() {
        /*
            r12 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "preloadTTPlayer  onPrepareSuccess  fileId:"
            r0.<init>(r1)
            java.lang.String r1 = r12.f88991a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.BizVideoPreloadLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            com.tencent.mm.plugin.appbrand.video.player.thumb.o r0 = com.tencent.mm.plugin.appbrand.video.player.thumb.o.f85643a
            java.lang.String r2 = r12.f88992b
            long r3 = r12.f88993c
            r0.e(r2, r3)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2d
            boolean r4 = wk5.n0.K(r1)     // Catch: java.lang.Exception -> L4e
            if (r4 == 0) goto L2b
            goto L2d
        L2b:
            r4 = r3
            goto L2e
        L2d:
            r4 = r2
        L2e:
            if (r4 == 0) goto L31
            goto L58
        L31:
            com.tencent.mm.sdk.platformtools.y3 r0 = r0.c()     // Catch: java.lang.Exception -> L4e
            java.lang.Object r0 = r0.i()     // Catch: java.lang.Exception -> L4e
            com.tencent.mm.sdk.platformtools.r4 r0 = (com.tencent.mm.sdk.platformtools.r4) r0     // Catch: java.lang.Exception -> L4e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4e
            java.lang.String r5 = "su"
            r4.<init>(r5)     // Catch: java.lang.Exception -> L4e
            r4.append(r1)     // Catch: java.lang.Exception -> L4e
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L4e
            r0.C(r1, r2)     // Catch: java.lang.Exception -> L4e
            goto L58
        L4e:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r2 = "MicroMsg.AppBrand.ThumbPlayerInitLogic"
            java.lang.String r3 = ""
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r3, r1)
        L58:
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r5 = 1379(0x563, double:6.813E-321)
            r7 = 52
            r9 = 1
            r11 = 0
            r4.idkeyStat(r5, r7, r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.l.onPrepareSuccess():void");
    }
}
