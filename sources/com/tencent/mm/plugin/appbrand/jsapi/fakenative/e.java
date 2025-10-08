package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.plugin.appbrand.k6;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "hideSplashScreenshot";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        k6 k6VarI0 = c0Var != null ? c0Var.I0() : null;
        if (k6VarI0 != null) {
            k6VarI0.g1(new d(k6VarI0, c0Var, i16, this));
        } else if (c0Var != null) {
            c0Var.a(i16, o("fail:internal error"));
        }
    }
}
