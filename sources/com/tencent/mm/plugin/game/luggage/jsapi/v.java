package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "deleteChatRoomMemberByUserName";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            kotlin.jvm.internal.o.d(q5Var);
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString("chatroomName");
        String strOptString2 = jSONObjectE.optString("userName");
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            kotlin.jvm.internal.o.d(q5Var);
            q5Var.a("invalid_params", null);
            return;
        }
        ((bu2.j0) ((cu2.f) bv4.n0.c(cu2.f.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.PluginGameChatRoom", "deleteChatRoomMemberByUserName  chatroomName = %s  userName = %s", strOptString, strOptString2);
        ((hu2.h) bv4.n0.c(hu2.h.class)).t8(strOptString, strOptString2);
        kotlin.jvm.internal.o.d(q5Var);
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
