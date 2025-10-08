package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d3 extends s5 {
    @Override // zc.c
    public String b() {
        return "privateOpenWeappFunctionalPage";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPrivateOpenWeappFunctionalPage", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).tf(jSONObject.optString("uuid"), jSONObject.optString("req_data"), null);
        bVar.a();
        ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).W = true;
    }
}
