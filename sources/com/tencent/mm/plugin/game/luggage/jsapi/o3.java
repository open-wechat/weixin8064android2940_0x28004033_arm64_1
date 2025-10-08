package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o3 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "queryHaowanPublish";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        JSONArray jSONArrayCa = (jSONObjectE == null || (jSONArrayOptJSONArray = jSONObjectE.optJSONArray("postIdList")) == null || jSONArrayOptJSONArray.length() == 0) ? ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).Ca(null, true) : ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).Ca(jSONArrayOptJSONArray, false);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", jSONArrayCa);
        } catch (JSONException unused) {
        }
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
