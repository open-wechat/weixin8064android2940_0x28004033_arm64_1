package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e2 extends s5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.l.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchMiniProgram", "invoke", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchMiniProgram", "data is null", null);
            q5Var.a("fail_null_data", null);
            return;
        }
        String strOptString = jSONObjectE.optString("targetAppId");
        String strOptString2 = jSONObjectE.optString("currentUrl");
        String strOptString3 = jSONObjectE.optString("preVerifyAppId");
        if (x8.K0(strOptString3)) {
            strOptString3 = jSONObjectE.optString("referrerAppId");
        }
        String str2 = strOptString3;
        if (x8.K0(strOptString)) {
            q5Var.a("invalid_targetAppId", null);
            return;
        }
        if (x8.K0(str2)) {
            q5Var.a("invalid_referrerAppId", null);
            return;
        }
        String strOptString4 = jSONObjectE.optString("envVersion");
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ca(context, strOptString2, str2, strOptString, !strOptString4.equals("trial") ? !strOptString4.equals("develop") ? 0 : 1 : 2, jSONObjectE.optString(ConstantsKinda.INTENT_LITEAPP_PATH), 0);
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
