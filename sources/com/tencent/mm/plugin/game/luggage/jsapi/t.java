package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class t extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "configLiveBrandName";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiConfigLiveBrandName", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiConfigLiveBrandName", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        String strOptString = jSONObject.optString("userName");
        if (x8.K0(strOptString)) {
            bVar.c("userName is null", null);
            return;
        }
        String strOptString2 = jSONObject.optString("reportStr");
        int iOptInt = jSONObject.optInt("bizType", 1);
        String strOptString3 = jSONObject.optString("byPass");
        com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a;
        x0Var.W1 = strOptString;
        if (x0Var.f172155t instanceof com.tencent.mm.plugin.game.luggage.page.u) {
            x0Var.L();
            String string = x0Var.f443453n.getString("rawUrl");
            com.tencent.mm.plugin.game.luggage.page.u uVar = (com.tencent.mm.plugin.game.luggage.page.u) x0Var.f172155t;
            uVar.Q = strOptString;
            uVar.R = strOptString2;
            uVar.S = iOptInt;
            uVar.T = string;
            uVar.U = strOptString3;
            uVar.post(new com.tencent.mm.plugin.game.luggage.page.s(uVar));
        }
        bVar.a();
    }
}
