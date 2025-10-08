package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes8.dex */
public class b implements com.tencent.mm.plugin.downloader.model.i1 {
    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        if (rg0.j1.a()) {
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC != null) {
                m2.j("MicroMsg.AppbrandFileDownloadCallback", "onTaskFailed, appId: %s, downloadInWifi: %b, isWifi: %b", aVarC.field_appId, Boolean.valueOf(aVarC.field_downloadInWifi), Boolean.valueOf(w4.y(a3.f181960a)));
                AppBrandDownloadState appBrandDownloadState = new AppBrandDownloadState();
                if (!aVarC.field_downloadInWifi || w4.y(a3.f181960a)) {
                    appBrandDownloadState.f74321d = "download_failed";
                } else {
                    appBrandDownloadState.f74321d = "download_wait_wifi";
                }
                appBrandDownloadState.f74322e = aVarC.field_downloadId;
                appBrandDownloadState.f74323f = aVarC.field_appId;
                appBrandDownloadState.f74325h = aVarC.field_totalSize;
                i.y(appBrandDownloadState);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        if (rg0.j1.a()) {
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC != null) {
                m2.j("MicroMsg.AppbrandFileDownloadCallback", "onTaskFinished, appId: " + aVarC.field_appId, null);
                if (aVarC.field_downloadInWifi) {
                    aVarC.field_downloadInWifi = false;
                    ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                    com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
                }
                AppBrandDownloadState appBrandDownloadState = new AppBrandDownloadState();
                appBrandDownloadState.f74321d = "download_succ";
                appBrandDownloadState.f74322e = aVarC.field_downloadId;
                appBrandDownloadState.f74323f = aVarC.field_appId;
                appBrandDownloadState.f74324g = 100L;
                appBrandDownloadState.f74325h = aVarC.field_totalSize;
                i.y(appBrandDownloadState);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
        rg0.j1.a();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
        if (rg0.j1.a()) {
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC != null) {
                AppBrandDownloadState appBrandDownloadState = new AppBrandDownloadState();
                appBrandDownloadState.f74321d = "download_progress_changed";
                appBrandDownloadState.f74322e = aVarC.field_downloadId;
                String str2 = aVarC.field_appId;
                appBrandDownloadState.f74323f = str2;
                long j19 = aVarC.field_totalSize;
                if (j19 != 0) {
                    long j26 = aVarC.field_downloadedSize;
                    appBrandDownloadState.f74324g = (long) ((j26 / j19) * 100.0f);
                    appBrandDownloadState.f74326i = (j26 * 100.0f) / j19;
                }
                m2.j("MicroMsg.AppbrandFileDownloadCallback", "onTaskProgressChanged, appId: %s, progress: %d", str2, Long.valueOf(appBrandDownloadState.f74324g));
                appBrandDownloadState.f74325h = aVarC.field_totalSize;
                i.y(appBrandDownloadState);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        rg0.j1.a();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        if (rg0.j1.a()) {
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC != null) {
                m2.j("MicroMsg.AppbrandFileDownloadCallback", "onTaskPaused, appId: " + aVarC.field_appId, null);
                AppBrandDownloadState appBrandDownloadState = new AppBrandDownloadState();
                if (!aVarC.field_downloadInWifi || w4.y(a3.f181960a)) {
                    appBrandDownloadState.f74321d = "download_paused";
                } else {
                    appBrandDownloadState.f74321d = "download_wait_wifi";
                }
                appBrandDownloadState.f74322e = aVarC.field_downloadId;
                appBrandDownloadState.f74323f = aVarC.field_appId;
                long j17 = aVarC.field_totalSize;
                appBrandDownloadState.f74325h = j17;
                if (j17 != 0) {
                    long j18 = aVarC.field_downloadedSize;
                    appBrandDownloadState.f74324g = (long) ((j18 / j17) * 100.0f);
                    appBrandDownloadState.f74326i = (j18 * 100.0f) / j17;
                }
                i.y(appBrandDownloadState);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        if (rg0.j1.a()) {
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC != null) {
                m2.j("MicroMsg.AppbrandFileDownloadCallback", "onTaskStarted, appId: " + aVarC.field_appId, null);
                AppBrandDownloadState appBrandDownloadState = new AppBrandDownloadState();
                appBrandDownloadState.f74321d = "download_started";
                appBrandDownloadState.f74322e = aVarC.field_downloadId;
                appBrandDownloadState.f74323f = aVarC.field_appId;
                long j17 = aVarC.field_totalSize;
                if (j17 != 0) {
                    long j18 = aVarC.field_downloadedSize;
                    appBrandDownloadState.f74324g = (long) ((j18 / j17) * 100.0f);
                    appBrandDownloadState.f74326i = (j18 * 100.0f) / j17;
                }
                appBrandDownloadState.f74325h = j17;
                i.y(appBrandDownloadState);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        if (rg0.j1.a()) {
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC != null) {
                m2.j("MicroMsg.AppbrandFileDownloadCallback", "onTaskRemoved, appId: " + aVarC.field_appId, null);
                AppBrandDownloadState appBrandDownloadState = new AppBrandDownloadState();
                appBrandDownloadState.f74321d = "download_removed";
                appBrandDownloadState.f74322e = aVarC.field_downloadId;
                appBrandDownloadState.f74323f = aVarC.field_appId;
                appBrandDownloadState.f74325h = aVarC.field_totalSize;
                i.y(appBrandDownloadState);
            }
        }
    }
}
