package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import dz0.w6;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.m9;

/* loaded from: classes.dex */
public final class r2 extends s5 {
    @Override // zc.c
    public String b() {
        return "openFinderTopicView";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) throws JSONException {
        boolean z16;
        try {
            String string = new JSONObject(str).getString("extInfo");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("extInfo", new JSONObject(string));
                Context contextXg = ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xg();
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                m9.f(b32.a1.f11528a, contextXg, jSONObject.toString(), null, 4, null);
                z16 = true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderTopicView", e16, "openFinderTopic exception", new Object[0]);
                z16 = false;
            }
            if (z16) {
                if (q5Var != null) {
                    q5Var.a(null, null);
                }
            } else if (q5Var != null) {
                q5Var.a("fail", null);
            }
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenFinderTopicView", "paras data error: " + e17.getMessage(), null);
            if (q5Var != null) {
                q5Var.a("fail", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
