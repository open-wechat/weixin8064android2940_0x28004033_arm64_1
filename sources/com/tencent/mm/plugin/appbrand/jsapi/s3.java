package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class s3 extends f {
    public static final int CTRL_INDEX = 876;
    public static final String NAME = "joinGroup";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l env, JSONObject data, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String appId = env.getAppId();
        if (appId == null || appId.length() == 0) {
            env.a(i16, o("fail:appId is null"));
            return;
        }
        String strOptString = data.optString("signature");
        String strOptString2 = data.optString("groupId");
        String strOptString3 = data.optString("nonceStr");
        r53.w2 w2Var = new r53.w2();
        w2Var.f342445d = appId;
        w2Var.f342448g = strOptString;
        w2Var.f342446e = strOptString2;
        w2Var.f342447f = strOptString3;
        ((hm.s) ((r53.y2) bv4.n0.c(r53.y2.class))).fa(env.getF139119d(), w2Var);
        env.a(i16, o("ok"));
    }
}
