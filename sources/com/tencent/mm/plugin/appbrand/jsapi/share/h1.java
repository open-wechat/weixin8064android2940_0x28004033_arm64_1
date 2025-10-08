package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class h1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 202;
    public static final String NAME = "showShareMenuWithShareTicket";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowShareMenuWithShareTicket", "invoke", null);
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 == null) {
            t8Var.a(i16, o("ok"));
            return;
        }
        p5VarL0.I0(3, false);
        com.tencent.mm.plugin.appbrand.menu.t0 t0VarU0 = p5VarL0.U0(3);
        if (t0VarU0 == null) {
            t8Var.a(i16, o("fail:menu item do not exist"));
            return;
        }
        t0VarU0.f81032d.i("enable_share_with_share_ticket", Boolean.TRUE);
        t8Var.a(i16, o("ok"));
    }
}
