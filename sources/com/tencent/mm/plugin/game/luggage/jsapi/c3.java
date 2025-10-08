package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.autogen.events.GameJsApiCommandEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.oe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c3 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "operateGameCenterMsg";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        JSONObject jSONObject;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateGameCenterMsg", "invokeInMM", null);
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateGameCenterMsg", "data is null", null);
            q5Var.a("invalid_data", null);
            return;
        }
        int iOptInt = jSONObject.optInt("cmd");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param");
        GameJsApiCommandEvent gameJsApiCommandEvent = new GameJsApiCommandEvent();
        oe oeVar = gameJsApiCommandEvent.f51707g;
        oeVar.f213762a = iOptInt;
        oeVar.f213763b = jSONObjectOptJSONObject.toString();
        gameJsApiCommandEvent.e();
        JSONObject jSONObject2 = new JSONObject();
        try {
            String str2 = gameJsApiCommandEvent.f51708h.f213832a;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject2.put("result", str2);
        } catch (JSONException unused2) {
        }
        q5Var.a(null, jSONObject2);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
