package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q2 extends s5 {
    @Override // zc.c
    public String b() {
        return "openFinderCreateAcctView";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderCreateAcctView", "invokeInOwn", null);
        if (str == null) {
            if (q5Var != null) {
                q5Var.a("data is null", null);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tipsWording");
                kotlin.jvm.internal.o.f(jSONObjectOptJSONObject, "optJSONObject(...)");
                jSONObject2.put("tipsWording", jSONObjectOptJSONObject);
                try {
                    pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    ((w6) f5Var).cb(context2, null, jSONObject2.toString(), false, new p2(q5Var));
                } catch (Exception unused) {
                    if (q5Var != null) {
                        q5Var.a("fail", null);
                    }
                }
            } catch (JSONException unused2) {
                if (q5Var != null) {
                    q5Var.a("fail", null);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenFinderCreateAcctView", "paras data error: " + e16.getMessage(), null);
            if (q5Var != null) {
                q5Var.a("data is null", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
