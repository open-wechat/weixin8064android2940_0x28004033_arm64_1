package com.tencent.mm.plugin.appbrand.jsapi.pay;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1465;
    public static final String NAME = "getAccessibilitySecureRiskInfo";

    public q() {
        je.a.a(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        af0.c.b("MicroMsg.JsApiGetAccessibilitySecureRiskInfoWC", "start JsApiGetAccessibilitySecureRiskInfoWC", new Object[0]);
        if (c0Var == null || jSONObject == null) {
            return;
        }
        df0.a.b(null, new o(), new p(c0Var, i16, this));
    }
}
