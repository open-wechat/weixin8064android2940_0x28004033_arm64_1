package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b2 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "openGameChatVc";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameChatUI", "invokeInMM", null);
        Intent intent = new Intent();
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameChatUI", "data:%s", str);
        long jOptLong = jSONObjectE.optLong("sourceid", 0L);
        long jOptLong2 = jSONObjectE.optLong(TPDownloadProxyEnum.USER_SSID, 0L);
        intent.putExtra("game_report_sourceid", jOptLong);
        intent.putExtra("game_report_ssid", jOptLong2);
        oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "game", "com.tencent.mm.plugin.game.ui.chat_tab.GameChatTabUI2", intent, null);
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
