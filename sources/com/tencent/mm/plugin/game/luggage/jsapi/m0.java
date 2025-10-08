package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getGameWeakNetInfo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        pv2.i iVar = pv2.i.f331122a;
        boolean z16 = pv2.i.b() != 4;
        int iB = pv2.i.b();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("weakNetDetailFlags", iB);
            jSONObject.put("underWeakNet", z16);
        } catch (JSONException unused) {
        }
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
