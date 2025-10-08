package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return ua.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        if (q5Var == null) {
            return;
        }
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString(gl.d4.COL_USERNAME);
        String strOptString2 = jSONObjectE.optString("appId");
        boolean z16 = true;
        if (strOptString == null || strOptString.length() == 0) {
            if (strOptString2 != null && strOptString2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                q5Var.a("invalid_params", null);
                return;
            }
        }
        String strOptString3 = jSONObjectE.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        int iOptInt = jSONObjectE.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadMiniProgramEnv", "preDownload.", null);
        ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).l4(strOptString, strOptString2, strOptString3, iOptInt);
        q5Var.a("", null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
