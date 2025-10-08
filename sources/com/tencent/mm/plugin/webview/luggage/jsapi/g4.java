package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g4 extends s5 {
    @Override // zc.c
    public String b() {
        return j61.b1.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        String strOptString;
        float fOptDouble;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetNavigationBarColor", "invoke", null);
        boolean z16 = bVar.f443392b.f380908c.optInt("actionCode") == 1;
        try {
            JSONObject jSONObjectOptJSONObject = bVar.f443392b.f380908c.optJSONObject("wxcolor");
            strOptString = jSONObjectOptJSONObject != null ? oj.C() ? jSONObjectOptJSONObject.optString("dark") : jSONObjectOptJSONObject.optString("light") : bVar.f443392b.f380908c.optString("color");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetNavigationBarColor", e16.getMessage(), null);
            strOptString = "";
            z16 = true;
        }
        try {
            fOptDouble = (float) bVar.f443392b.f380908c.optDouble("alpha", -1.0d);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetNavigationBarColor", e17.getMessage(), null);
            fOptDouble = -1.0f;
        }
        int iOptInt = bVar.f443392b.f380908c.optInt("iconDark", -1);
        if (z16) {
            com.tencent.mm.plugin.webview.luggage.e0 e0Var = (com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a;
            Context context = e0Var.f443406d;
            Object obj = u3.j.f369215a;
            e0Var.S = u3.f.a(context, R.color.f35426bk);
            e0Var.f172155t.f172678y = -1;
            e0Var.G();
        } else {
            com.tencent.mm.plugin.webview.luggage.e0 e0Var2 = (com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a;
            e0Var2.getClass();
            if (!x8.K0(strOptString)) {
                try {
                    int color = Color.parseColor(strOptString) | (-16777216);
                    e0Var2.R = true;
                    e0Var2.S = color;
                    e0Var2.f172155t.setActionBarColorValue(color);
                } catch (Exception unused) {
                }
            }
            e0Var2.f172155t.setIconDark(iOptInt);
            if (fOptDouble < 0.0f || fOptDouble > 1.0f) {
                e0Var2.G();
            } else {
                e0Var2.M.post(new com.tencent.mm.plugin.webview.luggage.n1(e0Var2, fOptDouble));
            }
        }
        bVar.a();
    }
}
