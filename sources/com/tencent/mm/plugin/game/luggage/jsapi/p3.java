package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "quitGameLifeChatroom";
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
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            bVar.c("invalid_params", null);
            return;
        }
        String strOptString = jSONObject.optString("chatroom_name");
        if (x8.K0(strOptString)) {
            bVar.c("invalid_params", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuitGameLifeChatroom", "chatRoomName:%s", strOptString);
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.game.ACTION_QUIT_CHAT_ROOM");
        intent.putExtra("chatroom_name", strOptString);
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent, com.tencent.mm.plugin.game.g0.f131039a);
        bVar.a();
        ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).p(true);
    }
}
