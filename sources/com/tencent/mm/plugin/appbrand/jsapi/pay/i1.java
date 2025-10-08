package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 682;
    public static final String NAME = "requestH5Transaction";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws ClassNotFoundException {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestH5Transaction", "invoke JsApiRequestH5Transaction!", null);
        if (c0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestH5Transaction", "fail:component is null", null);
            return;
        }
        Context f139119d = c0Var.getF139119d();
        if (f139119d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestH5Transaction", "fail:context is null", null);
            c0Var.a(i16, o("fail"));
            return;
        }
        String strOptString = jSONObject.optString("closeWebAfterPayDetailBack");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestH5Transaction", "close window: %s", strOptString);
        if (x8.D0("1", strOptString)) {
            x3.i(new h1(this, c0Var), 1000L);
        }
        Intent intent = new Intent();
        intent.putExtra("appId", c0Var.getAppId());
        intent.putExtra("timeStamp", jSONObject.optString("timeStamp"));
        intent.putExtra("nonceStr", jSONObject.optString("nonceStr"));
        intent.putExtra("packageExt", jSONObject.optString("package"));
        intent.putExtra("signtype", jSONObject.optString("signType"));
        intent.putExtra("paySignature", jSONObject.optString("paySign"));
        intent.putExtra("url", jSONObject.optString("url"));
        ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletManager", "startIbgOrder context %s from %s", f139119d, new c4());
        oq4.l.k(f139119d, "wallet_core", ".ui.ibg.WalletIbgOrderInfoUI", intent, true);
        c0Var.a(i16, o("ok"));
    }
}
