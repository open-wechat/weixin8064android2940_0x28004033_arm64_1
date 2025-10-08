package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n5 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "switchToGameTab";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSwitchToGameTab", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSwitchToGameTab", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        zc.d dVar = bVar.f443391a;
        Context context = ((com.tencent.mm.plugin.game.luggage.page.x0) dVar).f443406d;
        com.tencent.mm.plugin.game.luggage.page.l lVar = ((com.tencent.mm.plugin.game.luggage.page.x0) dVar).O1;
        String strOptString = jSONObject.optString("tabKey");
        if (lVar == null) {
            if (!TextUtils.equals(strOptString, "chat")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSwitchToGameTab", "is not tab page", null);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("game_msg_center_tab_type", jSONObject.optInt("chatVcSelectTab"));
            oq4.l.j(context, "game", ".ui.chat_tab.ChatRoomTabUI", intent, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("chatVcSelectTab", jSONObject.optInt("chatVcSelectTab"));
        bundle.putString("game_msg_ui_from_msgid", jSONObject.optString("interactMsgid"));
        if (jSONObject.optInt("chatVcSelectTab") != 0) {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, m5.class, new l5(this, strOptString, lVar, bVar));
            return;
        }
        if (!x8.K0(strOptString)) {
            lVar.d0(strOptString);
        }
        bVar.a();
    }
}
