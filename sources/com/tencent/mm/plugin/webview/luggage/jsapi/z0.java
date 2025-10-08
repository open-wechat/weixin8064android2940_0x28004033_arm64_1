package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z0 extends s5 {
    @Override // zc.c
    public String b() {
        return "getBrandWCPayRequest";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetBrandWCPayRequest", "invokeInOwn", null);
        MMActivity mMActivity = (MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).u());
            jSONObject.put("pay_scene", 3);
        } catch (JSONException unused) {
        }
        WalletJsapiData walletJsapiData = new WalletJsapiData(bVar.f443392b.f380908c);
        walletJsapiData.A = 1;
        walletJsapiData.H = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443453n.getString("ad_ux_info_for_jsapi_pay");
        walletJsapiData.I = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443453n.getString("common_ux_info_for_jsapi_pay");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetBrandWCPayRequest", "pay channel: %s, scene: %s, adUxInfo: %s, %s", Integer.valueOf(walletJsapiData.f181684v), Integer.valueOf(walletJsapiData.f181682t), walletJsapiData.H, walletJsapiData.I);
        y0 y0Var = new y0(this, bVar);
        ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
        int iHashCode = hashCode() & 65535;
        ((nb0.q) oVar).getClass();
        if (mq4.z.c(mMActivity, walletJsapiData, iHashCode, y0Var)) {
            return;
        }
        bVar.c("fail", null);
    }
}
