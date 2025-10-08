package com.tencent.mm.plugin.appbrand.jsapi.webview;

import c81.r1;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1418;
    private static final String NAME = "translateHTMLWebView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        k6 k6VarI0;
        k6 k6VarI02;
        l5 l5VarD0;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        p5 pageView = null;
        m2.j("Luggage.JsApiTranslateHTMLWebView", "translateHTMLWebView data: " + jSONObject, null);
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("translate", true) : true;
        if (c0Var != null && (k6VarI02 = c0Var.I0()) != null && (l5VarD0 = k6VarI02.d0()) != null) {
            pageView = l5VarD0.getPageView();
        }
        kotlin.jvm.internal.o.e(pageView, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.page.AppBrandPageViewWC");
        r1 r1VarF2 = ((h7) pageView).f2();
        if (c0Var == null || (k6VarI0 = c0Var.I0()) == null) {
            return;
        }
        k6VarI0.g1(new a0(zOptBoolean, r1VarF2, c0Var, i16, this));
    }
}
