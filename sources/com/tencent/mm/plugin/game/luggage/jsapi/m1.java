package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class m1 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "initGameLifeContact";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLife.JsApiInitGameLifeContact", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString("userName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLife.JsApiInitGameLifeContact", "userName:[%s]", strOptString);
        if (x8.K0(strOptString)) {
            q5Var.a("null_data", null);
            return;
        }
        ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).da(strOptString, new l1(this, q5Var));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
