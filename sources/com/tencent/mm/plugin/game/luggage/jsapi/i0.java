package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getGameCommInfo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetGameCommInfo", "invoke", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetGameCommInfo", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        int iOptInt = jSONObject.optInt("cmd", 0);
        String strOptString = jSONObject.optString("param");
        Bundle bundle = new Bundle();
        bundle.putInt("cmd", iOptInt);
        bundle.putString("param", strOptString);
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (iOptInt == 10008) {
                jSONObject2.put("page_start_time", ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).I1.f291024a);
                bVar.e(jSONObject2);
            } else if (iOptInt == 10009) {
                ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).J1 = x8.U(strOptString, System.currentTimeMillis());
                bVar.a();
            } else {
                com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, h0.class, new g0(this, bVar));
            }
        } catch (JSONException unused) {
            bVar.a();
        }
    }
}
