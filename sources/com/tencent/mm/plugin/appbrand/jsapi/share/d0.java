package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class d0 extends b0 {
    public static final int CTRL_INDEX = 773;
    public static final String NAME = "shareAppMessageToSpecificContactForFakeNativeDirectly";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.b0, com.tencent.mm.plugin.appbrand.jsapi.share.y
    /* renamed from: N */
    public a0 F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        a0 a0VarF = super.F(c0Var, jSONObject);
        if (!x8.K0(a0VarF.E) || !x8.K0(a0VarF.F)) {
            return a0VarF;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageToSpecificContactForFakeNativeDirectly", "openid and chatroom is null", null);
        throw new p("openid and chatroom is null");
    }
}
