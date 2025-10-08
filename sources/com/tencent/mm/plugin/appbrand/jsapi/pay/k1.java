package com.tencent.mm.plugin.appbrand.jsapi.pay;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k1 extends s1 {
    public static final int CTRL_INDEX = 431;
    public static final String NAME = "requestMallPayment";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.s1, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        if (jSONObject == null) {
            c0Var.a(i16, o("fail"));
            return;
        }
        try {
            jSONObject.put("appId", c0Var.getAppId());
            jSONObject.put("pay_for_wallet_type", 3);
            super.A(c0Var, jSONObject, i16);
            throw null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestMallPayment", e16.getMessage(), null);
            c0Var.a(i16, o("fail"));
        }
    }
}
