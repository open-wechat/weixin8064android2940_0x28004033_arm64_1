package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class k5 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "startGameLifeConversation";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLife.JsApiStartGameLifeConversation", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString("fromUserName");
        String strOptString2 = jSONObjectE.optString("toUserName");
        int iOptInt = jSONObjectE.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String strOptString3 = jSONObjectE.optString("ext_info");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLife.JsApiStartGameLifeConversation", "fromUserName:[%s] toUserName:[%s], scene:[%d], extInfo:[%s]", strOptString, strOptString2, Integer.valueOf(iOptInt), strOptString3);
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            q5Var.a("null_data", null);
        } else {
            ((cw2.m0) bv4.n0.c(cw2.m0.class)).fa(context, strOptString, strOptString2, iOptInt, x8.K0(strOptString3) ? null : new com.tencent.mm.protobuf.g(strOptString3.getBytes()), jSONObjectE.optString("reportInfo"));
            q5Var.a(null, null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
