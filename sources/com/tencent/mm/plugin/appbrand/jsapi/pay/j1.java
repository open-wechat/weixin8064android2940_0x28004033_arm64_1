package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j1 extends s1 {
    public static final int CTRL_INDEX = 691;
    public static final String NAME = "requestJointPayment";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.s1, com.tencent.mm.plugin.appbrand.jsapi.g
    public void i(oe oeVar) throws JSONException {
        JSONObject jSONObject = oeVar.f77596c;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) oeVar.f77595b;
        int i16 = oeVar.f77598e;
        if (jSONObject == null) {
            c0Var.a(i16, o("fail:invalid data"));
            return;
        }
        try {
            jSONObject.put("key_joint_pay", true);
            D(oeVar, 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestJointPayment", e16.getMessage(), null);
            c0Var.a(i16, o("fail"));
        }
    }
}
