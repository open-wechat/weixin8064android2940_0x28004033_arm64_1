package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.h27;

/* loaded from: classes8.dex */
public final class r0 extends n0 {
    private static final int CTRL_INDEX = 54;
    private static final String NAME = "authorize";

    /* renamed from: g */
    public final v55.n0 f75236g = new v55.n0(new r0$$a());

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0
    public void C(oe oeVar, o oVar) throws JSONException {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) oeVar.f77595b;
        JSONObject jSONObject = oeVar.f77596c;
        int i16 = oeVar.f77598e;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        AppBrandRuntime runtime = yVar.getRuntime();
        if (runtime instanceof k6 ? ((k6) runtime).P1.f81123d : false) {
            ((o1) this.f75236g.b()).C(oeVar, oVar);
            return;
        }
        JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = new JsApiAuthorize$AuthorizeTask();
        jsApiAuthorize$AuthorizeTask.f74874p = yVar.getAppId();
        if (oeVar.f77597d != null) {
            h27 h27Var = new h27();
            jsApiAuthorize$AuthorizeTask.f74875q = h27Var;
            h27Var.f400491d = oeVar.f77597d.optString("appId");
            ud.e eVar = (ud.e) yVar.getRuntime().T(ud.e.class, false);
            if (eVar != null) {
                h27 h27Var2 = jsApiAuthorize$AuthorizeTask.f74875q;
                h27Var2.f400493f = eVar.a(h27Var2.f400491d);
            }
        }
        jsApiAuthorize$AuthorizeTask.f74873o = "authorize";
        h21.o0 o0VarI0 = yVar.getRuntime().i0();
        if (o0VarI0 != null) {
            jsApiAuthorize$AuthorizeTask.f74877s = o0VarI0.f258277r.f71036d;
        }
        AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(yVar.getAppId());
        if (appBrandStatObjectD != null) {
            jsApiAuthorize$AuthorizeTask.I = appBrandStatObjectD.f82713f;
        }
        jsApiAuthorize$AuthorizeTask.Q = G(jSONObject.optJSONArray("scope"), yVar.getRuntime());
        String string = jSONObject.toString();
        jsApiAuthorize$AuthorizeTask.f74867f = this;
        jsApiAuthorize$AuthorizeTask.f74868g = yVar;
        jsApiAuthorize$AuthorizeTask.f74871m = string;
        jsApiAuthorize$AuthorizeTask.f74870i = i16;
        jsApiAuthorize$AuthorizeTask.f74869h = new s0(jsApiAuthorize$AuthorizeTask, oVar);
        jsApiAuthorize$AuthorizeTask.F = new Bundle();
        if (yVar instanceof t8) {
            jsApiAuthorize$AuthorizeTask.f74866J = 1;
        } else if (yVar instanceof p5) {
            jsApiAuthorize$AuthorizeTask.f74866J = 2;
        }
        yVar.getRuntime().keep(new t0(jsApiAuthorize$AuthorizeTask));
        jsApiAuthorize$AuthorizeTask.d();
    }
}
