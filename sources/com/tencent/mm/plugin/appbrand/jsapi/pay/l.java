package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.plugin.appbrand.jsapi.f implements com.tencent.mm.plugin.appbrand.jsapi.g {
    public static final int CTRL_INDEX = 86;
    public static final String NAME = "bindPaymentCard";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        throw new UnsupportedOperationException();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.g
    public void i(oe oeVar) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) oeVar.f77595b;
        JSONObject jSONObject = oeVar.f77597d;
        JSONObject jSONObject2 = oeVar.f77596c;
        int i16 = oeVar.f77598e;
        if (jSONObject2 == null) {
            c0Var.a(i16, o("fail"));
            return;
        }
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail"));
            return;
        }
        try {
            if (f.d(c0Var, jSONObject2, jSONObject, false)) {
                AppBrandJsApiPayService.INSTANCE.startBindBankcard(activityP0, c0Var.I0().H1(), jSONObject2, new k(this, c0Var, i16));
            } else {
                c0Var.a(i16, o("fail illegal appId"));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiBindPaymentCard", e16.getMessage(), null);
            c0Var.a(i16, o("fail"));
        }
    }
}
