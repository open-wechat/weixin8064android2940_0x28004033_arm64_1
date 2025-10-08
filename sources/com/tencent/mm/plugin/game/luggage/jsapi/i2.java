package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i2 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "openGameTabHome";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameTabHome", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        if (com.tencent.mm.plugin.game.luggage.p.b(context)) {
            q5Var.a("exist_tab", null);
            return;
        }
        String strOptString = jSONObjectE.optString("tabKey");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameTabHome", "tabKey:[%s]", strOptString);
        long jOptLong = jSONObjectE.optLong("sourceid", 0L);
        long jOptLong2 = jSONObjectE.optLong(TPDownloadProxyEnum.USER_SSID, 0L);
        Intent intent = new Intent();
        intent.putExtra("from_find_more_friend", false);
        intent.putExtra("game_report_from_scene", 5);
        intent.putExtra("start_time", System.currentTimeMillis());
        intent.putExtra("default_game_tab_key", strOptString);
        intent.putExtra("disable_game_page_swipe", true);
        intent.putExtra("game_report_sourceid", jOptLong);
        intent.putExtra("game_report_ssid", jOptLong2);
        oq4.l.j(context, "game", ".ui.GameCenterUI", intent, null);
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
