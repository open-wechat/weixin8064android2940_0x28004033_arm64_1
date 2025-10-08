package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i1 extends s5 {
    @Override // zc.c
    public String b() {
        return "getOpenDeviceId";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetOpenDeviceId", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetOpenDeviceId", "data is null", null);
            q5Var.a("fail", null);
            return;
        }
        String strOptString = jSONObjectE.optString("preVerifyAppId");
        String strG = vn.w0.g(true);
        String strK = vn.w0.k();
        if (x8.K0(strG) || x8.K0(strK) || x8.K0(strOptString)) {
            q5Var.a("fail", null);
            return;
        }
        String strA = com.tencent.mm.sdk.platformtools.z2.a(com.tencent.mm.sdk.platformtools.z2.a(strOptString + strG));
        String strA2 = com.tencent.mm.sdk.platformtools.z2.a(com.tencent.mm.sdk.platformtools.z2.a(strOptString + strK));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceid", strA);
            jSONObject.put("newDeviceId", strA2);
        } catch (JSONException unused) {
        }
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
