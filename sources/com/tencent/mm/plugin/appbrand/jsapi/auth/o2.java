package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class o2 extends n0 {
    public static final int CTRL_INDEX = 52;
    public static final String NAME = "login";

    public o2() {
        new w2();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0
    public void C(oe oeVar, o oVar) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = oeVar.f77595b;
        JSONObject jSONObject = oeVar.f77596c;
        int i16 = oeVar.f77598e;
        final JsApiLogin$LoginTask jsApiLogin$LoginTask = new JsApiLogin$LoginTask();
        jsApiLogin$LoginTask.f74900p = lVar.getAppId();
        jsApiLogin$LoginTask.f74899o = "login";
        h21.o0 o0Var = (h21.o0) lVar.b(h21.o0.class);
        if (o0Var != null) {
            jsApiLogin$LoginTask.f74904t = o0Var.f258277r.f71036d;
        }
        AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(lVar.getAppId());
        if (appBrandStatObjectD != null) {
            jsApiLogin$LoginTask.A = appBrandStatObjectD.f82713f;
        }
        String string = jSONObject.toString();
        jsApiLogin$LoginTask.f74893f = this;
        jsApiLogin$LoginTask.f74894g = lVar;
        jsApiLogin$LoginTask.f74897m = string;
        jsApiLogin$LoginTask.f74896i = i16;
        jsApiLogin$LoginTask.f74895h = new g2(jsApiLogin$LoginTask, oVar);
        jsApiLogin$LoginTask.f74910z = new Bundle();
        if (lVar instanceof t8) {
            jsApiLogin$LoginTask.B = 1;
        } else if (lVar instanceof p5) {
            jsApiLogin$LoginTask.B = 2;
        }
        if (lVar instanceof com.tencent.mm.plugin.appbrand.y) {
            ((com.tencent.mm.plugin.appbrand.y) lVar).getRuntime().keep(new c65.a() { // from class: com.tencent.mm.plugin.appbrand.jsapi.auth.JsApiLogin$LoginTask$$a
                @Override // c65.a
                public final void dead() {
                    jsApiLogin$LoginTask.r();
                }
            });
        }
        jsApiLogin$LoginTask.d();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0, com.tencent.mm.plugin.appbrand.jsapi.g
    public void i(oe oeVar) throws JSONException {
        JSONObject jSONObject = oeVar.f77596c;
        try {
            if (!jSONObject.has("requestInQueue")) {
                jSONObject.put("requestInQueue", false);
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "invoke put KEY_IN_QUEUE e=%s", e16.getMessage());
        }
        super.i(oeVar);
    }
}
