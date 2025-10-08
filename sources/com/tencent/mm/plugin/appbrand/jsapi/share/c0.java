package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class c0 extends z {
    public static final int CTRL_INDEX = 552;
    public static final String NAME = "shareAppMessageToSpecificContactDirectly";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public q F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        q qVarF = super.F(c0Var, jSONObject);
        if (x8.K0(qVarF.E) && x8.K0(qVarF.F)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageToSpecificContactDirectly", "openid and chatroom is null", null);
            throw new p("openid and chatroom is null");
        }
        qVarF.M = jSONObject.optBoolean("useForChatTool", false);
        return qVarF;
    }
}
