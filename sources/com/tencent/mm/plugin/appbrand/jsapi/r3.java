package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class r3 extends f {
    public static final int CTRL_INDEX = 875;
    public static final String NAME = "bindGroup";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String appId = lVar != null ? lVar.getAppId() : null;
        if (appId == null || appId.length() == 0) {
            if (lVar != null) {
                lVar.a(i16, o("fail:appId is null"));
                return;
            }
            return;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("signature") : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("groupId") : null;
        String strOptString3 = jSONObject != null ? jSONObject.optString("nonceStr") : null;
        r53.w2 w2Var = new r53.w2();
        w2Var.f342445d = appId;
        w2Var.f342448g = strOptString;
        w2Var.f342446e = strOptString2;
        w2Var.f342447f = strOptString3;
        ((hm.s) ((r53.y2) bv4.n0.c(r53.y2.class))).da(lVar.getContext(), w2Var, new q3(lVar, i16, this));
    }
}
