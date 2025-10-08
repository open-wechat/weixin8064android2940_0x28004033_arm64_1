package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n3 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "publishHaowanEdition";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        String strGa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPublishHaowanEdition", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_data", null);
            return;
        }
        String strOptString = jSONObjectE.optString("postId");
        boolean zOptBoolean = jSONObjectE.optBoolean("compressImg", true);
        if (x8.K0(strOptString)) {
            JSONArray jSONArrayOptJSONArray = jSONObjectE.optJSONArray("localIds");
            int iOptInt = jSONObjectE.optInt("from");
            int iOptInt2 = jSONObjectE.optInt("postType");
            String strOptString2 = jSONObjectE.optString("extra");
            int iOptInt3 = jSONObjectE.optInt("sourceSceneId");
            int iOptInt4 = jSONObjectE.optInt("MiniGamePublish", 0);
            vt2.m1 m1Var = new vt2.m1();
            m1Var.f386096a = iOptInt4 == 1;
            m1Var.f386098c = jSONObjectE.optInt("needDelAfterPost", 0) == 1;
            m1Var.f386097b = jSONObjectE.optString("videoId");
            strGa = ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).ga(iOptInt, iOptInt2, jSONArrayOptJSONArray, strOptString2, zOptBoolean, iOptInt3, m1Var);
        } else {
            strGa = ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).sa(strOptString);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("postId", strGa);
        } catch (JSONException unused) {
        }
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
