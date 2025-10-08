package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class mc extends f {
    public static final int CTRL_INDEX = 249;
    public static final String NAME = "setEnableDebug";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = (com.tencent.luggage.sdk.jsapi.component.service.x) lVar;
        boolean zOptBoolean = jSONObject.optBoolean("enableDebug", false);
        if (xVar.I0().i0().f28828w == zOptBoolean) {
            xVar.a(i16, o("ok"));
        } else {
            com.tencent.mm.plugin.appbrand.menu.devtools.m.d(xVar, xVar.getAppId(), zOptBoolean);
            xVar.a(i16, o("ok"));
        }
    }
}
