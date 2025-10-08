package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 693;
    public static final String NAME = "getWCPayOverseaPrepayRequest";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWCPayOverseaPrepayRequest", "invoke JsApiGetWCPayOverseaPrepayRequest!", null);
        if (c0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetWCPayOverseaPrepayRequest", "fail:component is null", null);
            return;
        }
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetWCPayOverseaPrepayRequest", "fail:context is null", null);
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        WalletJsapiData walletJsapiData = new WalletJsapiData(jSONObject);
        walletJsapiData.A = 2;
        if (f.b(activityP0, new u(this, walletJsapiData, new t(this, activityP0, c0Var, i16)))) {
            return;
        }
        c0Var.a(i16, o("fail"));
    }
}
