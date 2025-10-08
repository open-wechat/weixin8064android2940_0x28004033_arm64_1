package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r6 extends f {
    public static final int CTRL_INDEX = 988;
    public static final String NAME = "jumpRedPacketEnvelopePreview";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        com.tencent.mm.ipcinvoker.d0.f(com.tencent.mm.sdk.platformtools.z9.f182649a, new Bundle(), q6.class);
        String strOptString = jSONObject.optString("url");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiJumpRedPacketEnvelopePreview", "preview red packet envelope: %s", strOptString);
        Intent intent = new Intent();
        intent.putExtra("Chat_User", "1@fackuser");
        intent.putExtra("finish_direct", true);
        HashMap map = new HashMap();
        map.put("key_red_packet_preview_url", strOptString);
        map.put("key_red_packet_preview_scene", "0");
        intent.putExtra("key_red_packet_preview_extraInfo", map);
        oq4.l.u(activityU, ".ui.chatting.ChattingUI", intent, null);
        c0Var.a(i16, o("ok"));
    }
}
