package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 149;
    public static final String NAME = "requestPaymentToBank";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        try {
            jSONObject.put("appId", c0Var.getAppId());
            AppBrandJsApiPayService.INSTANCE.startPayToBank(activityP0, c0Var.I0().H1(), jSONObject, new t1(this, c0Var, i16));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestPaymentToBank", e16.getMessage(), null);
            c0Var.a(i16, o("fail"));
        }
    }
}
