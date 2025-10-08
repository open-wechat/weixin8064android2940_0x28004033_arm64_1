package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class p extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "removeSplashScreenshot";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var == null) {
            return;
        }
        if (!(xc1.g.f422326f.a() && c0Var.I0().a0().U1)) {
            c0Var.a(i16, o("fail:not supported"));
            return;
        }
        String appId = c0Var.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        df0.a.c(new JsApiRemoveSplashScreenshot$RemoveParams(appId, c0Var.I0().f70472o.f72851g), o.f76206d, null, 4, null);
        c0Var.a(i16, o("ok"));
    }
}
