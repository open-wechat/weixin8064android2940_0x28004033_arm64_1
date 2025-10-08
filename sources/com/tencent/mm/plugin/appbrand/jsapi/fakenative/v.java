package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.k6;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class v extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "saveSplashScreenshot";

    static {
        new q(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 env = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        k6 k6VarI0 = env != null ? env.I0() : null;
        if (k6VarI0 == null) {
            if (env != null) {
                env.a(i16, o("fail:internal error"));
                return;
            }
            return;
        }
        kotlin.jvm.internal.o.g(env, "env");
        if (!(xc1.g.f422326f.a() && env.I0().a0().U1)) {
            env.a(i16, o("fail:not supported"));
            return;
        }
        if (k6VarI0.f70480s != null) {
            env.a(i16, o("fail: not ready for screenshot"));
            return;
        }
        i6.a(env.getAppId()).getClass();
        ma5.g gVarA = ma5.h.a();
        gVarA.m(k6VarI0);
        gVarA.s(new r(k6VarI0, env, i16, this)).l(new u(k6VarI0, env, i16, this)).B();
    }
}
