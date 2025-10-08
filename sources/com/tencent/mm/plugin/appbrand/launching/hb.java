package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import wq4.u20;

/* loaded from: classes8.dex */
public class hb extends db {

    /* renamed from: h */
    public final String f79781h;

    /* renamed from: i */
    public final int f79782i;

    /* renamed from: m */
    public final WxaAttributes$WxaVersionInfo f79783m;

    /* renamed from: n */
    public final x5 f79784n;

    /* renamed from: o */
    public final QualitySession f79785o;

    /* renamed from: p */
    public volatile boolean f79786p = false;

    /* renamed from: q */
    public final boolean f79787q = com.tencent.mm.plugin.appbrand.debugger.a.a();

    /* renamed from: r */
    public final boolean f79788r = com.tencent.mm.plugin.appbrand.jsruntime.h1.a(true);

    public hb(String str, int i16, String str2, String str3, int i17, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo, int i18, ICommLibReader iCommLibReader, QualitySession qualitySession, com.tencent.luggage.sdk.launching.p pVar, boolean z16, boolean z17) {
        this.f79781h = str;
        this.f79782i = i16;
        this.f79785o = qualitySession;
        this.f79783m = wxaAttributes$WxaVersionInfo;
        u20 u20Var = new u20();
        u20Var.f411237d = i17;
        pVar.a(u20Var);
        if (z17) {
            u20Var.f411239f = 1;
        } else {
            u20Var.f411239f = z16 ? 102 : 101;
        }
        this.f79784n = new ib(this, str, i16, i18, str2, str3, wxaAttributes$WxaVersionInfo, iCommLibReader, qualitySession, u20Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db
    public String f() {
        return "MicroMsg.AppBrand.PrepareStepCheckAppPkgWrapper";
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db
    public final void g(boolean z16) {
        this.f79684g = z16;
        Callable callable = this.f79784n;
        if (callable instanceof w5) {
            ((n8) ((w5) callable)).f79943p = z16;
        } else if (callable instanceof db) {
            ((db) callable).g(z16);
        }
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: i */
    public WxaPkgWrappingInfo call() throws InterruptedException {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f79782i)) {
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = this.f79783m;
            if (wxaAttributes$WxaVersionInfo.B >= 0 && wxaAttributes$WxaVersionInfo.f73023d > 0) {
                ((com.tencent.mm.plugin.appbrand.appcache.nb) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appcache.nb.class)).G0(this.f79781h, wxaAttributes$WxaVersionInfo.f73023d, wxaAttributes$WxaVersionInfo.B);
            }
        }
        WxaPkgWrappingInfo wxaPkgWrappingInfo = (WxaPkgWrappingInfo) ((n8) this.f79784n).call();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (wxaPkgWrappingInfo != null) {
            if (this.f79786p) {
                com.tencent.mm.plugin.appbrand.keylogger.w.f(this.f79781h, KSProcessWeAppLaunch.stepPrepareResourceSubProcessCodePkg_Download, "", jCurrentTimeMillis, jCurrentTimeMillis2);
            } else {
                com.tencent.mm.plugin.appbrand.keylogger.w.f(this.f79781h, KSProcessWeAppLaunch.stepPrepareResourceSubProcessCodePkg_DB, "", jCurrentTimeMillis, jCurrentTimeMillis2);
            }
        } else if (this.f79786p) {
            com.tencent.mm.plugin.appbrand.keylogger.w.d(this.f79781h, KSProcessWeAppLaunch.stepPrepareResourceSubProcessCodePkg_Download, "", "", jCurrentTimeMillis, jCurrentTimeMillis2);
        } else {
            com.tencent.mm.plugin.appbrand.keylogger.w.d(this.f79781h, KSProcessWeAppLaunch.stepPrepareResourceSubProcessCodePkg_DB, "", "", jCurrentTimeMillis, jCurrentTimeMillis2);
        }
        try {
            z8.a(this.f79785o.f83042d, wxaPkgWrappingInfo != null, jCurrentTimeMillis2 - jCurrentTimeMillis);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PrepareStepCheckAppPkgWrapper", "call() reportUpdateResultAfterVersionFallbackIfNeed get exception %s", th6);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppPkgWrapper", "call() for appId:%s, WEAKNET_MOCK:%b, hasDownload:%b", this.f79781h, Boolean.valueOf(this.f79787q), Boolean.valueOf(this.f79786p));
        if (this.f79787q && this.f79786p) {
            Thread.sleep(60000L);
        } else if (this.f79788r && this.f79786p && wxaPkgWrappingInfo != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            com.tencent.mm.plugin.appbrand.service.i.a(this.f79781h, wxaPkgWrappingInfo, com.tencent.mm.plugin.appbrand.utils.e3.f85182a, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.hb$$a
                @Override // java.lang.Runnable
                public final void run() {
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(1L, TimeUnit.MINUTES);
            } catch (InterruptedException unused) {
            }
        }
        return wxaPkgWrappingInfo;
    }

    public void j(int i16) {
    }

    public void k() {
        this.f79786p = true;
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f79782i)) {
            com.tencent.mm.plugin.appbrand.appcache.j5.b();
        }
    }
}
