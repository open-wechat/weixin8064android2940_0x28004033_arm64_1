package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b implements com.tencent.mm.plugin.downloader.model.g1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f307511d;

    public b(k kVar) {
        this.f307511d = kVar;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onTaskFailed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
        m2.j("MicroMsg.AdDownloadApkMgr", "onTaskFailed, id=" + j16 + ", errCode=" + i16, null);
        k kVar = this.f307511d;
        if (k.b(kVar) != null) {
            k.b(kVar).f(j16);
        }
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.a aVarO0 = gVar.f264692d.O0(j16);
        this.f307511d.r(aVarO0, 4001006, j16, null);
        k.c(kVar, aVarO0, 8, j16);
        i iVarH = kVar.h(j16);
        if (iVarH != null && iVarH.f307568p == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 31);
        }
        pw3.d0.a("ad_app_download_failed", z16 ? "1" : "0", i16, (int) j16, "");
        if (aVarO0 != null) {
            mt3.t tVar = mt3.t.f306821d;
            String str = aVarO0.field_rawAppId;
            tVar.a(str, new mt3.r(str, 4, 0));
        }
        SnsMethodCalculate.markEndTimeMs("onTaskFailed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("onTaskFinished", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
        m2.j("MicroMsg.AdDownloadApkMgr", "onTaskFinished, reset MSG_CHECK_INSTALL, id=" + j16, null);
        k kVar = this.f307511d;
        if (k.b(kVar) != null) {
            k.b(kVar).c(j16);
            k.d(kVar);
        }
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.a aVarO0 = gVar.f264692d.O0(j16);
        this.f307511d.r(aVarO0, 4001009, j16, null);
        k.c(kVar, aVarO0, 3, j16);
        if (aVarO0 != null) {
            m2.j("MicroMsg.AdDownloadApkMgr", "onTaskFinished, autoDownload is " + aVarO0.field_autoDownload + ", appId is " + aVarO0.field_rawAppId + ", op is 4, id is " + j16, null);
            if (aVarO0.field_autoInstall) {
                i16 = 1958;
                this.f307511d.r(aVarO0, 4001010, j16, new g(2));
                k.c(kVar, aVarO0, 4, j16);
            } else {
                i16 = 1958;
            }
        } else {
            i16 = 1958;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 77);
            pw3.d0.a("ad_app_download_exp", "", 1, 4, "id=" + j16);
            m2.e("MicroMsg.AdDownloadApkMgr", "onTaskFinished, info is null, op is 4, id is " + j16, null);
        }
        i iVarH = kVar.h(j16);
        if (iVarH != null && iVarH.f307568p == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(i16, 30);
        }
        if (aVarO0 != null) {
            mt3.t tVar = mt3.t.f306821d;
            String str2 = aVarO0.field_rawAppId;
            tVar.a(str2, new mt3.r(str2, 3, 0));
        }
        SnsMethodCalculate.markEndTimeMs("onTaskFinished", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
        SnsMethodCalculate.markStartTimeMs("onTaskMd5Checking", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
        m2.j("MicroMsg.AdDownloadApkMgr", "onTaskMd5Checking, remove MSG_CHECK_INSTALL, id=" + j16, null);
        k.d(this.f307511d);
        SnsMethodCalculate.markEndTimeMs("onTaskMd5Checking", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    @Override // com.tencent.mm.plugin.downloader.model.g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(long r7, java.lang.String r9, long r10, long r12) {
        /*
            r6 = this;
            java.lang.String r9 = "onTaskProgressChanged"
            java.lang.String r10 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r10)
            mx3.k r11 = r6.f307511d
            mx3.f r12 = mx3.k.b(r11)
            if (r12 == 0) goto L51
            java.lang.Class<com.tencent.mm.plugin.downloader.api.g> r12 = com.tencent.mm.plugin.downloader.api.g.class
            bv4.m r12 = bv4.n0.c(r12)
            com.tencent.mm.plugin.downloader.api.g r12 = (com.tencent.mm.plugin.downloader.api.g) r12
            hs1.g r12 = (hs1.g) r12
            r12.requireAccountInitialized()
            os1.b r12 = r12.f264692d
            os1.a r12 = r12.O0(r7)
            if (r12 == 0) goto L51
            long r0 = r12.field_downloadedSize
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 < 0) goto L43
            long r4 = r12.field_totalSize
            int r13 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r13 <= 0) goto L43
            r2 = 100
            long r0 = r0 * r2
            long r0 = r0 / r4
            int r13 = (int) r0
            mx3.f r0 = mx3.k.b(r11)
            r0.d(r7, r13)
            mx3.k.d(r11)
            goto L44
        L43:
            r13 = 0
        L44:
            mt3.t r7 = mt3.t.f306821d
            java.lang.String r8 = r12.field_rawAppId
            mt3.r r11 = new mt3.r
            r12 = 1
            r11.<init>(r8, r12, r13)
            r7.a(r8, r11)
        L51:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.b.n(long, java.lang.String, long, long):void");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("onTaskResumed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
        m2.j("MicroMsg.AdDownloadApkMgr", "onTaskResumed, reset MSG_CHECK_INSTALL, id=" + j16, null);
        k kVar = this.f307511d;
        if (k.b(kVar) != null) {
            k.b(kVar).e(j16);
        }
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.a aVarO0 = gVar.f264692d.O0(j16);
        if (aVarO0 != null) {
            mt3.t tVar = mt3.t.f306821d;
            String str2 = aVarO0.field_rawAppId;
            tVar.a(str2, new mt3.r(str2, 1, 0));
        }
        this.f307511d.r(aVarO0, 4001005, j16, null);
        k.c(kVar, aVarO0, 7, j16);
        k.d(kVar);
        SnsMethodCalculate.markEndTimeMs("onTaskResumed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        SnsMethodCalculate.markStartTimeMs("onTaskPaused", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
        m2.j("MicroMsg.AdDownloadApkMgr", "onTaskPaused, remove MSG_CHECK_INSTALL, id=" + j16, null);
        k kVar = this.f307511d;
        if (k.b(kVar) != null) {
            k.b(kVar).g(j16);
        }
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.a aVarO0 = gVar.f264692d.O0(j16);
        this.f307511d.r(aVarO0, 4001004, j16, null);
        k.c(kVar, aVarO0, 6, j16);
        if (aVarO0 != null) {
            mt3.t tVar = mt3.t.f306821d;
            String str = aVarO0.field_rawAppId;
            tVar.a(str, new mt3.r(str, 2, 0));
        }
        k.d(kVar);
        SnsMethodCalculate.markEndTimeMs("onTaskPaused", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("onTaskStarted", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
        k kVar = this.f307511d;
        if (k.b(kVar) != null) {
            k.b(kVar).b(j16);
        }
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.a aVarO0 = gVar.f264692d.O0(j16);
        this.f307511d.r(aVarO0, 4001001, j16, null);
        k.c(kVar, aVarO0, 1, j16);
        m2.j("MicroMsg.AdDownloadApkMgr", "onTaskStarted, id=" + j16, null);
        if (aVarO0 != null) {
            mt3.t tVar = mt3.t.f306821d;
            String str2 = aVarO0.field_rawAppId;
            tVar.a(str2, new mt3.r(str2, 1, 0));
        }
        SnsMethodCalculate.markEndTimeMs("onTaskStarted", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        SnsMethodCalculate.markStartTimeMs("onTaskRemoved", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
        m2.j("MicroMsg.AdDownloadApkMgr", "onTaskRemoved, id=" + j16, null);
        k kVar = this.f307511d;
        if (k.b(kVar) != null) {
            k.b(kVar).a(j16);
        }
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.a aVarO0 = gVar.f264692d.O0(j16);
        k.c(kVar, aVarO0, 2, j16);
        if (aVarO0 != null) {
            mt3.t tVar = mt3.t.f306821d;
            String str = aVarO0.field_rawAppId;
            tVar.a(str, new mt3.r(str, 0, 0));
        }
        SnsMethodCalculate.markEndTimeMs("onTaskRemoved", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$1");
    }
}
