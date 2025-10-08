package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class q4 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "setBlackList";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLife.JsApiSetBlackList", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString("userName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLife.JsApiSetBlackList", "userName:[%s]", strOptString);
        if (x8.K0(strOptString)) {
            q5Var.a("null_data", null);
            return;
        }
        if (!jSONObjectE.has(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH)) {
            q5Var.a("switch_null", null);
            return;
        }
        try {
            boolean z16 = jSONObjectE.getBoolean(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH);
            boolean zOptBoolean = jSONObjectE.optBoolean("associateWxGameAccount", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLife.JsApiSetBlackList", "JsApiSetBlackList setBlack:%b,associateWxGameAccount:%b", Boolean.valueOf(z16), Boolean.valueOf(zOptBoolean));
            ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).sa(strOptString, z16, zOptBoolean, new p4(this, q5Var));
        } catch (JSONException unused) {
            q5Var.a("switch_error", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
