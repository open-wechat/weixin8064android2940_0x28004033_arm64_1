package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.autogen.events.QueryGameLifeMsgEvent;
import dl.ep;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class b0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "fetchGameCenterEntranceInfo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        if (q5Var == null || context == null) {
            return;
        }
        QueryGameLifeMsgEvent queryGameLifeMsgEvent = new QueryGameLifeMsgEvent();
        queryGameLifeMsgEvent.e();
        vt2.r0 r0Var = vt2.q0.f386108a;
        vt2.p0 p0Var = r0Var.f386110a;
        if (p0Var == null) {
            ep epVar = queryGameLifeMsgEvent.f51983g;
            if (epVar.f212729c == null) {
                q5Var.a("sessionid is null", null);
                return;
            } else {
                ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).da(epVar.f212729c, new a0(queryGameLifeMsgEvent, this, q5Var));
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        String str2 = p0Var.f386104a;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("iconUrl", str2);
        String str3 = p0Var.f386105b;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("wording", str3);
        String str4 = p0Var.f386106c;
        jSONObject.put("noticeId", str4 != null ? str4 : "");
        jSONObject.put("msgType", p0Var.f386107d);
        q5Var.a(null, jSONObject);
        com.tencent.mm.sdk.platformtools.m2.j("fetchGameCenterEntranceInfo", "cacheMsg exist iconUrl = " + p0Var.f386104a + "  , wording = " + p0Var.f386105b + ", msgType= " + p0Var.f386107d, null);
        r0Var.f386110a = null;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
