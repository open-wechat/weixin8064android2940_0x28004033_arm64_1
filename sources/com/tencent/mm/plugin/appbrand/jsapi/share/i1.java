package com.tencent.mm.plugin.appbrand.jsapi.share;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 779;
    public static final String NAME = "showShareTimelineMenu";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowShareTimelineMenu", "invoke showShareTimelineMenu", null);
        if (c0Var == null) {
            c0Var.a(i16, o("fail"));
            return;
        }
        if (c0Var.l0() == null) {
            c0Var.a(i16, o("fail"));
        } else if (c0Var.l0().U0(4) == null) {
            c0Var.a(i16, o("fail"));
        } else {
            c0Var.l0().U0(4).f81031c = false;
            c0Var.a(i16, o("ok"));
        }
    }
}
