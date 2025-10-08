package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.apihelpers.CronetRequestCompletionListener;

/* loaded from: classes8.dex */
public final class c0 implements CronetRequestCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f71086a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f71087b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j8 f71088c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f71089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k11.b f71090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.res.downloader.model.v[] f71091f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f71092g;

    public c0(com.tencent.mm.vfs.r6 r6Var, String str, j8 j8Var, String str2, k11.b bVar, com.tencent.mm.pluginsdk.res.downloader.model.v[] vVarArr, CountDownLatch countDownLatch) {
        this.f71086a = r6Var;
        this.f71087b = str;
        this.f71088c = j8Var;
        this.f71089d = str2;
        this.f71090e = bVar;
        this.f71091f = vVarArr;
        this.f71092g = countDownLatch;
    }

    public final void a(UrlResponseInfo urlResponseInfo, Exception exc) {
        com.tencent.mm.pluginsdk.res.downloader.model.v vVar = new com.tencent.mm.pluginsdk.res.downloader.model.v(this.f71088c, exc, urlResponseInfo != null ? urlResponseInfo.getHttpStatusCode() : 0, 3);
        vVar.f179433j.putBoolean("RESPONSE_KEY_USE_CHROMIUM_CRONET", true);
        this.f71091f[0] = vVar;
        this.f71092g.countDown();
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onCanceled(UrlResponseInfo urlResponseInfo) {
        com.tencent.mm.pluginsdk.res.downloader.model.v vVar = new com.tencent.mm.pluginsdk.res.downloader.model.v(this.f71088c, (Exception) null, 0, 4);
        vVar.f179433j.putBoolean("RESPONSE_KEY_USE_CHROMIUM_CRONET", true);
        this.f71091f[0] = vVar;
        this.f71092g.countDown();
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onFailed(UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        a(urlResponseInfo, cronetException);
        this.f71086a.l();
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onSucceeded(UrlResponseInfo info, Object obj) {
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = info.getHttpStatusCode() == 200 || info.getHttpStatusCode() == 206;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChromiumCronetPerformer", "onCronetTaskCompleted, succeed:%b, statusCode:%d, urlKey:%s", Boolean.valueOf(z16), Integer.valueOf(info.getHttpStatusCode()), this.f71087b);
        if (!z16) {
            a(info, null);
            return;
        }
        j8 j8Var = this.f71088c;
        j8Var.getClass();
        com.tencent.mm.pluginsdk.res.downloader.model.v vVar = new com.tencent.mm.pluginsdk.res.downloader.model.v("AppBrandWxaPkgDownloader", j8Var.f(), j8Var.f71216i, j8Var.e(), -1L, null, 2, null);
        k11.b bVar = this.f71090e;
        String str = bVar.f179415c;
        String str2 = this.f71089d;
        if (!ym5.l.c(str2, str)) {
            com.tencent.mm.vfs.w6.x(str2, bVar.f179415c);
        }
        info.getNegotiatedProtocol();
        this.f71091f[0] = vVar;
        Bundle bundle = vVar.f179433j;
        bundle.putInt("RESPONSE_KEY_DNS_TYPE", 0);
        bundle.putBoolean("RESPONSE_KEY_USE_CHROMIUM_CRONET", true);
        if (kotlin.jvm.internal.o.b(info.getNegotiatedProtocol(), "h2")) {
            bundle.putBoolean("RESPONSE_KEY_USE_HTTP2", true);
        } else if (kotlin.jvm.internal.o.b(info.getNegotiatedProtocol(), "h3")) {
            bundle.putBoolean("RESPONSE_KEY_USE_HTTP3", true);
        }
        this.f71092g.countDown();
    }
}
