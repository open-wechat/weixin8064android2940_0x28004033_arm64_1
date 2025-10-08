package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "handleDeviceInfo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        if (q5Var == null || context == null) {
            return;
        }
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("input data is invalidate", null);
            return;
        }
        String strOptString = jSONObjectE.optString("action");
        com.tencent.mm.sdk.platformtools.m2.j("handleDeviceInfo", "handleDeviceInfo action=%s", strOptString);
        if (kotlin.jvm.internal.o.b(x61.x0.NAME, strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.j("handleDeviceInfo", x61.x0.NAME, null);
            double dOptDouble = jSONObjectE.optDouble("data", -1.0d);
            if (dOptDouble < 0.0d || dOptDouble > 1.0d) {
                q5Var.a("volume should in 0.0-1.0", null);
            } else {
                com.tencent.mm.plugin.appbrand.utils.s4.b(new i1(context, dOptDouble, this, q5Var));
            }
        }
        if (kotlin.jvm.internal.o.b(x61.j0.NAME, strOptString)) {
            com.tencent.mm.plugin.appbrand.utils.s4.b(new h1(context, q5Var, this));
        }
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
