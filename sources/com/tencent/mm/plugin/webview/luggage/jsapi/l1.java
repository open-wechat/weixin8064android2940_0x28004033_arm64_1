package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l1 extends s5 {
    @Override // zc.c
    public String b() {
        return "getUserConfig";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            boolean zG = dw4.b.f216875a.g(true);
            boolean zB = js4.d.b();
            jSONObject.put("isAccessibilityMode", zG);
            jSONObject.put("isCareMode", zB);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetUserConfig", "isAccessibilityMode:%b, isCareMode:%b", Boolean.valueOf(zG), Boolean.valueOf(zB));
        } catch (JSONException unused) {
        }
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
