package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f2 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "openGameLifeChatroom";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameLifeChatroom", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString("chatroom_name");
        if (x8.K0(strOptString)) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString2 = jSONObjectE.optString("chatroom_icon");
        boolean zOptBoolean = jSONObjectE.optBoolean("is_auto_join", false);
        long jOptLong = jSONObjectE.optLong("sourceid", 0L);
        long jOptLong2 = jSONObjectE.optLong(TPDownloadProxyEnum.USER_SSID, 0L);
        boolean zOptBoolean2 = jSONObjectE.optBoolean("backToRoomList", false);
        int iOptInt = jSONObjectE.optInt("targetChannelId", -1);
        long jOptLong3 = jSONObjectE.optLong("targetSeq", -1L);
        boolean zOptBoolean3 = jSONObjectE.optBoolean("is_real_time", false);
        String strOptString3 = jSONObjectE.optString("extInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameLifeChatroom", "chatRoomName:%s, iconUrl:%s, isAutoJoin:%b, sourceId:%d, ssid:%d, backToRoomList:%b, targetChannelId:%s, targetSeq:%s", strOptString, strOptString2, Boolean.valueOf(zOptBoolean), Long.valueOf(jOptLong), Long.valueOf(jOptLong2), Boolean.valueOf(zOptBoolean2), Integer.valueOf(iOptInt), Long.valueOf(jOptLong3));
        ((MMActivity) context).mmSetOnActivityResultCallback(new e2(this, context, q5Var));
        cu2.e eVar = new cu2.e(strOptString, strOptString2, jOptLong2, jOptLong, zOptBoolean, null);
        eVar.f206150j = 3345;
        eVar.f206146f = zOptBoolean2;
        eVar.f206149i = jOptLong3;
        eVar.f206148h = iOptInt;
        eVar.f206151k = zOptBoolean3;
        eVar.f206152l = strOptString3;
        ((bu2.j0) ((cu2.f) bv4.n0.c(cu2.f.class))).getClass();
        bu2.n.f18076b = true;
        if (GameChatRoomUI.S6(context, eVar, null, null, true)) {
            return;
        }
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
