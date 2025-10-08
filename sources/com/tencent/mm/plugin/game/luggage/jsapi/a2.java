package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.autogen.events.OpenGameCenterEvent;
import dl.sn;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a2 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "openGameCenter";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameCenter", "JsonData = %s", str);
            OpenGameCenterEvent openGameCenterEvent = new OpenGameCenterEvent();
            sn snVar = openGameCenterEvent.f51945g;
            snVar.f214104a = jSONObject;
            snVar.f214105b = context;
            openGameCenterEvent.e();
            q5Var.a(null, null);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenGameCenter", "json parse exception", null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
