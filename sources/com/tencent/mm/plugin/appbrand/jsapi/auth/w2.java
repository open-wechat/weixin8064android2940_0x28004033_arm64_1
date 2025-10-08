package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.gs3;
import wq4.hs3;
import wq4.j17;

/* loaded from: classes8.dex */
public final class w2 extends n0 implements w {

    @Deprecated
    public static final int CTRL_INDEX = 52;

    @Deprecated
    public static final String NAME = "login";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0
    public void C(oe invokeContext, o oVar) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) invokeContext.f77595b;
        int i16 = invokeContext.f77598e;
        r rVar = r.f75235a;
        gs3 gs3Var = new gs3();
        gs3Var.f400242d = yVar.getAppId();
        gs3Var.f400247i = yVar.getRuntime().f70472o.f72851g;
        j17 j17Var = new j17();
        f(j17Var, yVar);
        gs3Var.f400248m = j17Var;
        ((e65.q) rVar.a(yVar, "/cgi-bin/mmbiz-bin/js-login", gs3Var, hs3.class).i(new s2(yVar, i16, this)).s(new t2(yVar, i16, this)).b(new u2(oVar))).p(new v2(oVar, yVar, i16, this));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0, com.tencent.mm.plugin.appbrand.jsapi.g
    public void i(oe invokeContext) throws JSONException {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        JSONObject jSONObject = invokeContext.f77596c;
        try {
            if (!jSONObject.has("requestInQueue")) {
                jSONObject.put("requestInQueue", false);
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.JsApiLoginLU", "invoke put KEY_IN_QUEUE e=" + e16.getMessage(), null);
        }
        super.i(invokeContext);
    }
}
