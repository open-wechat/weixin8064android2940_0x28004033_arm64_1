package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.c9;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l4 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "sendGameNameCard";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            q5Var.a("data is null", null);
            return;
        }
        c9.a(jSONObject.optString("img_url"));
        k4 k4Var = new k4(this, 1, jSONObject, q5Var);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ds2.r rVar = new ds2.r();
        rVar.f215816a = true;
        rVar.f215817b = 1;
        rVar.f215818c = k4Var;
        by4.a aVar = new by4.a();
        aVar.m(ds2.v.f215831a.b(jSONObject.optString("card_image_url"), jSONObject.optString("card_desc"), jSONObject.optString("card_nick_name"), jSONObject.optString("card_tail"), jSONObject.optString("card_link"), new HashMap()));
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da((MMActivity) context, aVar, rVar);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
