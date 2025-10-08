package com.tencent.mm.plugin.appbrand;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import com.tencent.mm.weapp_core.WeAppDownloader;

/* loaded from: classes8.dex */
public final class of extends WeAppDownloader {
    @Override // com.tencent.mm.weapp_core.WeAppDownloader
    public void onCanceled(long j16) {
        Object objRemove;
        synchronized (qf.f82658c) {
            objRemove = qf.f82659d.remove(Long.valueOf(j16));
        }
        pf pfVar = (pf) objRemove;
        if (pfVar != null) {
            com.tencent.mm.plugin.appbrand.appcache.p6 p6Var = (com.tencent.mm.plugin.appbrand.appcache.p6) pfVar;
            com.tencent.mm.plugin.appbrand.appcache.j8 j8Var = p6Var.f71318a;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeAppCoreDownloadPerformer", "notifyTimeout for urlKey:%s", j8Var.f());
            com.tencent.mm.pluginsdk.res.downloader.model.v vVar = new com.tencent.mm.pluginsdk.res.downloader.model.v(j8Var, (Exception) null, 0, 4);
            vVar.f179433j.putBoolean("RESPONSE_KEY_USE_WEAPP_CORE", true);
            p6Var.f71321d[0] = vVar;
            p6Var.f71322e.countDown();
        }
        downloadFinished(j16);
    }

    @Override // com.tencent.mm.weapp_core.WeAppDownloader
    public void onFailed(long j16, long j17, String errMsg) {
        Object objRemove;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        synchronized (qf.f82658c) {
            objRemove = qf.f82659d.remove(Long.valueOf(j16));
        }
        pf pfVar = (pf) objRemove;
        if (pfVar != null) {
            com.tencent.mm.plugin.appbrand.appcache.p6 p6Var = (com.tencent.mm.plugin.appbrand.appcache.p6) pfVar;
            p6Var.a(j17, errMsg);
            p6Var.f71323f.l();
        }
        downloadFinished(j16);
    }

    @Override // com.tencent.mm.weapp_core.WeAppDownloader
    public void onProgress(long j16, long j17, long j18) {
        Object obj;
        synchronized (qf.f82658c) {
            obj = qf.f82659d.get(Long.valueOf(j16));
        }
        pf pfVar = (pf) obj;
        if (pfVar != null) {
            com.tencent.mm.plugin.appbrand.appcache.p6 p6Var = (com.tencent.mm.plugin.appbrand.appcache.p6) pfVar;
            com.tencent.mm.plugin.appbrand.appcache.l8 l8Var = (com.tencent.mm.plugin.appbrand.appcache.l8) p6Var.f71318a.f179437g;
            if (l8Var != null) {
                long j19 = j18 > j17 ? j17 : j18;
                l8Var.d(p6Var.f71318a.f(), new WxaPkgLoadProgress(j17 <= 0 ? 0 : fi5.d.b(ji5.p.e((j19 * 100.0f) / j17, 0.0f, 100.0f)), j19, j17));
            }
        }
    }

    @Override // com.tencent.mm.weapp_core.WeAppDownloader
    public void onSuccess(long j16, long j17, String negotiatedProtocol) {
        Object objRemove;
        kotlin.jvm.internal.o.g(negotiatedProtocol, "negotiatedProtocol");
        synchronized (qf.f82658c) {
            objRemove = qf.f82659d.remove(Long.valueOf(j16));
        }
        pf pfVar = (pf) objRemove;
        if (pfVar != null) {
            com.tencent.mm.plugin.appbrand.appcache.p6 p6Var = (com.tencent.mm.plugin.appbrand.appcache.p6) pfVar;
            boolean z16 = j17 == 200 || j17 == 206;
            Boolean boolValueOf = Boolean.valueOf(z16);
            Long lValueOf = Long.valueOf(j17);
            com.tencent.mm.plugin.appbrand.appcache.j8 j8Var = p6Var.f71318a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppCoreDownloadPerformer", "onSuccess, succeed:%b, statusCode:%d, key:%s, proto:%s", boolValueOf, lValueOf, j8Var.f(), negotiatedProtocol);
            if (z16) {
                com.tencent.mm.pluginsdk.res.downloader.model.v vVar = new com.tencent.mm.pluginsdk.res.downloader.model.v("AppBrandWxaPkgDownloader", j8Var.f(), j8Var.f71216i, j8Var.e(), -1L, null, 2, null);
                k11.b bVar = p6Var.f71320c;
                String str = bVar.f179415c;
                String str2 = p6Var.f71319b;
                if (!ym5.l.c(str2, str)) {
                    com.tencent.mm.vfs.w6.x(str2, bVar.f179415c);
                }
                p6Var.f71321d[0] = vVar;
                Bundle bundle = vVar.f179433j;
                bundle.putInt("RESPONSE_KEY_DNS_TYPE", 0);
                bundle.putBoolean("RESPONSE_KEY_USE_WEAPP_CORE", true);
                if (kotlin.jvm.internal.o.b(negotiatedProtocol, "h2")) {
                    bundle.putBoolean("RESPONSE_KEY_USE_HTTP2", true);
                } else if (kotlin.jvm.internal.o.b(negotiatedProtocol, "h3")) {
                    bundle.putBoolean("RESPONSE_KEY_USE_HTTP3", true);
                }
                p6Var.f71322e.countDown();
            } else {
                p6Var.a(j17, "Download failed with status code: " + j17);
            }
        }
        downloadFinished(j16);
    }
}
