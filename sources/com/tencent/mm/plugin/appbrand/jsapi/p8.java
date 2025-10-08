package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p8 extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "opNativeRedDot";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String strOptString = jSONObject.optString("op");
        int iOptInt = jSONObject.optInt("redDotType", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpNativeRedDot", "op:%s redDotType:%d", strOptString, Integer.valueOf(iOptInt));
        strOptString.getClass();
        if (strOptString.equals("clear")) {
            sb1.b.a(iOptInt);
            lVar.a(i16, o("ok"));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiOpNativeRedDot", "unknown op:%s", strOptString);
            lVar.a(i16, o("fail unknown op"));
        }
    }
}
