package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class v9 extends f {
    public static final int CTRL_INDEX = 201;
    public static final String NAME = "openUrl";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        String strOptString = jSONObject.optString("url");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            t8Var.a(i16, o("fail"));
            return;
        }
        String strOptString2 = jSONObject.optString("pageOrientation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenUrl", "pageOrientation:%s", strOptString2);
        Context f139119d = t8Var.getF139119d();
        if (f139119d == null) {
            t8Var.a(i16, o("fail"));
            return;
        }
        p1 p1Var = new p1();
        p1Var.f77612c = t8Var;
        ((q1) t8Var.B(q1.class)).B(f139119d, strOptString, strOptString2, p1Var);
        t8Var.a(i16, o("ok"));
    }
}
