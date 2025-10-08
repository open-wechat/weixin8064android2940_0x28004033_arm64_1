package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class e9 extends f {
    public static final int CTRL_INDEX = 0;
    public static final String NAME = "openLink";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) lVar;
        String strOptString = jSONObject.optString("url");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            p5Var.a(i16, o("fail"));
            return;
        }
        p1 p1Var = new p1();
        p1Var.f77612c = p5Var;
        ((q1) p5Var.B(q1.class)).B(p5Var.getF139119d(), strOptString, "", p1Var);
        p5Var.a(i16, o("ok"));
    }
}
