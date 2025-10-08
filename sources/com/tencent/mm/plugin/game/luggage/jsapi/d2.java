package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d2 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "openGameDetail";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("JsApiOpenGameDetail", "data is null", null);
            q5Var.a("null_data", null);
            return;
        }
        String strOptString = jSONObjectE.optString("appId");
        String strOptString2 = jSONObjectE.optString("promotionId");
        String strOptString3 = jSONObjectE.optString("currentUrl");
        String strOptString4 = jSONObjectE.optString("preVerifyAppId");
        if (strOptString4 == null || strOptString4.length() == 0) {
            strOptString4 = "wx62d9035fd4fd2059";
        }
        String str2 = strOptString4;
        com.tencent.mm.sdk.platformtools.m2.j("JsApiOpenGameDetail", "JsApiOpenGameDetail appId:%s, promotionId:%s", strOptString, strOptString2);
        ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Ia(context, str2, strOptString3, "game", strOptString, strOptString2, new c2(this, q5Var));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
