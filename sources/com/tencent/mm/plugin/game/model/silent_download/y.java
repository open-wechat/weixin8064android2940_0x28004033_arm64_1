package com.tencent.mm.plugin.game.model.silent_download;

/* loaded from: classes9.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f132036d;

    public y(z zVar) {
        this.f132036d = zVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r11 = this;
            com.tencent.mm.plugin.game.model.silent_download.z r0 = r11.f132036d
            com.tencent.mm.plugin.game.model.silent_download.n r1 = r0.f132037d
            boolean r1 = r1.field_isFirst
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L54
            java.lang.Class<vt2.s1> r1 = vt2.s1.class
            bv4.m r1 = bv4.n0.c(r1)
            vt2.s1 r1 = (vt2.s1) r1
            com.tencent.mm.plugin.game.p1 r1 = (com.tencent.mm.plugin.game.p1) r1
            com.tencent.mm.plugin.game.model.silent_download.v r1 = r1.Ca()
            com.tencent.mm.plugin.game.model.silent_download.n r4 = r0.f132037d
            java.lang.String r4 = r4.field_appId
            r1.getClass()
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            java.lang.String r6 = "MicroMsg.GameSilentDownloadStorage"
            if (r5 == 0) goto L2f
            r1 = 0
            java.lang.String r4 = "updateFirstFlag: appid is null"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r1)
            goto L52
        L2f:
            java.lang.String r5 = "GameSilentDownload"
            java.lang.String r7 = "isFirst"
            java.lang.String r8 = "appId"
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r7, r8, r4}
            java.lang.String r7 = "update %s set %s=0 where %s='%s'"
            java.lang.String r4 = java.lang.String.format(r7, r4)
            boolean r1 = r1.execSQL(r5, r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r4 = "updateFirstFlag ret:%b"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r1)
        L52:
            r1 = r2
            goto L62
        L54:
            long r4 = com.tencent.mm.sdk.platformtools.x8.i1()
            com.tencent.mm.plugin.game.model.silent_download.n r1 = r0.f132037d
            long r6 = r1.field_nextCheckTime
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L61
            goto L52
        L61:
            r1 = r3
        L62:
            if (r1 == 0) goto Lc7
            com.tencent.mm.plugin.game.model.silent_download.c0 r1 = r0.f132038e
            com.tencent.mm.plugin.game.model.silent_download.n r0 = r0.f132037d
            java.lang.String r0 = r0.field_appId
            r1.getClass()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}
            java.lang.String r5 = "MicroMsg.GameSilentDownloader"
            java.lang.String r6 = "gamelog.download, push_download, query quota, source:%d, appid:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            com.tencent.mm.modelbase.l r4 = new com.tencent.mm.modelbase.l
            r4.<init>()
            r5 = 2819(0xb03, float:3.95E-42)
            r4.f66577d = r5
            r4.f66578e = r3
            r4.f66579f = r3
            java.lang.String r5 = "/cgi-bin/mmgame-bin/checkappdownloadquota"
            r4.f66576c = r5
            wt2.a r5 = new wt2.a
            r5.<init>()
            r5.f417163d = r2
            r5.f417165f = r0
            java.lang.Class<hx.q1> r2 = hx.q1.class
            bv4.m r2 = bv4.n0.c(r2)
            hx.q1 r2 = (hx.q1) r2
            gx.p1 r2 = (gx.p1) r2
            r2.getClass()
            os1.a r2 = com.tencent.mm.plugin.downloader.model.m0.d(r0)
            if (r2 == 0) goto Lb1
            java.lang.String r6 = r2.field_downloadUrl
            r5.f417164e = r6
            long r6 = r2.field_downloadedSize
            r5.f417166g = r6
        Lb1:
            r4.f66574a = r5
            wt2.b r2 = new wt2.b
            r2.<init>()
            r4.f66575b = r2
            com.tencent.mm.modelbase.o r2 = r4.a()
            com.tencent.mm.plugin.game.model.silent_download.a0 r4 = new com.tencent.mm.plugin.game.model.silent_download.a0
            r4.<init>(r1, r0)
            com.tencent.mm.modelbase.c3.d(r2, r4, r3)
            goto Ld9
        Lc7:
            td0.a r5 = td0.a.a()
            r6 = 12
            com.tencent.mm.plugin.game.model.silent_download.n r0 = r0.f132037d
            java.lang.String r7 = r0.field_appId
            java.lang.String r8 = "random_time"
            r9 = 0
            r5.b(r6, r7, r8, r9)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.silent_download.y.run():void");
    }
}
