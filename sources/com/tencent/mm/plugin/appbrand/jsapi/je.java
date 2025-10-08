package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;
import wq4.nk6;
import wq4.ok6;

/* loaded from: classes4.dex */
public final class je extends f {

    @Deprecated
    public static final int CTRL_INDEX = 313;

    @Deprecated
    public static final String NAME = "verifyPlugin";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 service = (com.tencent.mm.plugin.appbrand.t8) lVar;
        kotlin.jvm.internal.o.g(service, "service");
        if (jSONObject == null || !jSONObject.has("data")) {
            service.a(i16, o("fail:invalid data"));
            return;
        }
        String str = "appId[" + service.getAppId() + "] callbackId[" + i16 + ']';
        nk6 nk6Var = new nk6();
        nk6Var.f405727d = service.getAppId();
        nk6Var.f405728e = jSONObject.optString("data");
        com.tencent.mm.plugin.appbrand.networking.c0 c0Var = (com.tencent.mm.plugin.appbrand.networking.c0) service.B(com.tencent.mm.plugin.appbrand.networking.c0.class);
        if (c0Var != null) {
            c0Var.z0("/cgi-bin/mmbiz-bin/wxaapp/verifyplugin", nk6Var.f405727d, nk6Var, ok6.class).b(new ie(str, service, i16, this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.FULLSDK.JsApiVerifyPlugin", str + " NULL cgiService", null);
        service.a(i16, o("fail:internal error"));
    }
}
