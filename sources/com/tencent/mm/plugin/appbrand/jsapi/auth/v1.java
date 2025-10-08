package com.tencent.mm.plugin.appbrand.jsapi.auth;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1041;
    public static final String NAME = "chooseLicensePlate";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) {
        com.tencent.mm.plugin.appbrand.y env = (com.tencent.mm.plugin.appbrand.y) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        ((rd5.t0) rd5.t0.f344539d).B(new u1(env, i16, this));
    }
}
