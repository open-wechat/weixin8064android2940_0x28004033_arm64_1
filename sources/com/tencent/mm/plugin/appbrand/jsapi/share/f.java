package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 203;
    public static final String NAME = "hideShareMenu";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHideShareMenu", "invoke", null);
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 != null) {
            p5VarL0.I0(3, true);
        }
        t8Var.a(i16, o("ok"));
    }
}
