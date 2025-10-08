package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1139;
    public static final String NAME = "shareFinderShop";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            m2.s("MicroMsg.Finder.JsApiShareFinderShop", "invoke, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.Finder.JsApiShareFinderShop", "invoke, data is null", null);
            t8Var.a(i16, o("fail:data is null"));
            return;
        }
        JsApiShareFinderShop$ShareFinderShopRequest jsApiShareFinderShop$ShareFinderShopRequest = new JsApiShareFinderShop$ShareFinderShopRequest();
        jsApiShareFinderShop$ShareFinderShopRequest.b(jSONObject.toString());
        x0 x0Var = new x0(t8Var, i16, this);
        Context f139119d = t8Var.getF139119d();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, jsApiShareFinderShop$ShareFinderShopRequest, x0Var, null);
    }
}
