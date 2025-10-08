package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.autogen.events.SetGameTabEvent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class w4 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "setGameTab";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetGameTab", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetGameTab", "data is null", null);
            bVar.c("null_data", null);
        } else {
            if (((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).O1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetGameTab", "is not tab page", null);
                bVar.c("not_tab", null);
                return;
            }
            SetGameTabEvent setGameTabEvent = new SetGameTabEvent();
            setGameTabEvent.f52107g.f214780a = jSONObject.toString();
            setGameTabEvent.e();
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(jSONObject.toString()), v4.class, null);
            bVar.a();
        }
    }
}
