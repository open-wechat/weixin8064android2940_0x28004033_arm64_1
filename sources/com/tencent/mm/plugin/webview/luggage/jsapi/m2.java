package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m2 extends r5 {
    @Override // zc.c
    public String b() {
        return "openBizChat";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        try {
            String strOptString = new JSONObject(str).optString(gl.d4.COL_USERNAME);
            if (x8.K0(strOptString)) {
                q5Var.a("param_err", null);
                return;
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strOptString, true);
            if (d3VarN == null || !d3VarN.o2()) {
                q5Var.a("not biz username", null);
                return;
            }
            if (!d3VarN.u2()) {
                q5Var.a("open_biz_chat", null);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("Chat_User", strOptString);
            intent.putExtra("finish_direct", true);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
            q5Var.a(null, null);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenBizChat", "parase json fail", null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
