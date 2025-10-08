package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class n5 extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "functionalPageStartGame";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 service = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        kotlin.jvm.internal.o.g(service, "service");
        String strOptString = jSONObject != null ? jSONObject.optString("url", "index.html") : null;
        String str = strOptString != null ? strOptString : "index.html";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiFunctionalPageStartGame", "invoke: ".concat(str), null);
        com.tencent.mm.plugin.appbrand.page.u2 currentPage = service.I0().d0().getCurrentPage();
        if (currentPage == null || !(currentPage instanceof jd.h)) {
            service.a(i16, o("fail: current page is null or not GamePage"));
            return;
        }
        jd.h hVar = (jd.h) currentPage;
        hVar.setCurrentUrl(str);
        com.tencent.mm.plugin.appbrand.page.p5 currentPageView = hVar.getCurrentPageView();
        kotlin.jvm.internal.o.e(currentPageView, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.page.AppBrandPageViewWC");
        com.tencent.mm.plugin.appbrand.report.model.h hVar2 = ((com.tencent.mm.plugin.appbrand.page.h7) currentPageView).B1;
        kotlin.jvm.internal.o.e(hVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.report.AppBrandPageViewStatisticsWC");
        com.tencent.mm.plugin.appbrand.report.q0 q0Var = (com.tencent.mm.plugin.appbrand.report.q0) hVar2;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        q0Var.f83036h = System.currentTimeMillis() - q0Var.f82887a.f83313b.getStartTime();
        q0Var.f83038j = str;
        q0Var.f83037i = true;
        service.a(i16, o("ok"));
    }
}
