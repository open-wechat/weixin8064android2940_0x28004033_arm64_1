package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public class d implements g11.p {

    /* renamed from: a */
    public final /* synthetic */ g f84419a;

    public d(g gVar) {
        this.f84419a = gVar;
    }

    @Override // g11.p
    public void a(String str) {
        g11.l0 l0Var = this.f84419a.f84498g;
        if (l0Var != null) {
            g11.b0 b0Var = (g11.b0) l0Var;
            if ("launch".equalsIgnoreCase(str)) {
                com.tencent.mm.plugin.appbrand.ad.jsapi.k kVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.k();
                kVar.f70595i = str;
                kVar.x(b0Var.g());
                com.tencent.mm.plugin.appbrand.ad.jsapi.i iVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.i();
                iVar.f70591i = str;
                iVar.x(b0Var.g());
                final com.tencent.mm.plugin.appbrand.k6 k6Var = b0Var.f234989b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "tryResetPageOrientation[AppBrandSplashAd], appId:%s, reset orientation before onRuntimeInitialized", k6Var.f70470m);
                k6Var.e1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$d
                    @Override // java.lang.Runnable
                    public final void run() {
                        db1.e eVar;
                        AppBrandRuntime appBrandRuntime = k6Var;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "tryResetPageOrientation[AppBrandSplashAd], appId:%s, reset orientation after onRuntimeInitialized", appBrandRuntime.f70470m);
                        if (appBrandRuntime.d0() == null || appBrandRuntime.d0().getPageView() == null || (eVar = (db1.e) appBrandRuntime.d0().getPageView().P0(db1.e.class)) == null) {
                            return;
                        }
                        String requestedOrientation = eVar.getRequestedOrientation();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "tryResetPageOrientation[AppBrandSplashAd], appId:%s, request orientation:%s", appBrandRuntime.f70470m, requestedOrientation);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(requestedOrientation)) {
                            return;
                        }
                        eVar.e(null);
                    }
                });
                b0Var.j();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "onSplashAdViewContainerHide", null);
                b0Var.f234997j = true;
                b0Var.b();
                if (b0Var.g() != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "destroyServiceAdComponentView", null);
                    com.tencent.mm.plugin.appbrand.service.c0 c0VarG = b0Var.g();
                    g11.r rVar = c0VarG.V;
                    if (rVar != null) {
                        rVar.i();
                        c0VarG.V = null;
                    }
                }
                b0Var.a();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                b0Var.f234995h = System.currentTimeMillis();
            }
        }
    }

    @Override // g11.p
    public void onDetach() {
        g11.l0 l0Var = this.f84419a.f84498g;
        if (l0Var != null) {
            g11.b0 b0Var = (g11.b0) l0Var;
            b0Var.getClass();
            com.tencent.mm.plugin.appbrand.ad.jsapi.k kVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.k();
            kVar.f70595i = "launch";
            kVar.x(b0Var.g());
            com.tencent.mm.plugin.appbrand.ad.jsapi.i iVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.i();
            iVar.f70591i = "launch";
            iVar.x(b0Var.g());
        }
    }
}
