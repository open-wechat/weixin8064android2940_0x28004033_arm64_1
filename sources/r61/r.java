package r61;

import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.report.z2;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import wq4.q07;

/* loaded from: classes8.dex */
public class r extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 108;
    public static final String NAME = "reportRealtimeAction";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        try {
            C((ge.n) c0Var.getRuntime(), c0Var instanceof com.tencent.luggage.sdk.jsapi.component.b ? (com.tencent.luggage.sdk.jsapi.component.b) c0Var : (com.tencent.luggage.sdk.jsapi.component.b) ((t8) c0Var).m0(com.tencent.luggage.sdk.jsapi.component.b.class), jSONObject);
            c0Var.a(i16, o("ok"));
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiReportRealtimeAction", "report by service(%s), e = %s", c0Var.getAppId(), e16);
            c0Var.a(i16, o("fail:internal error"));
        }
    }

    public final void C(ge.n nVar, com.tencent.luggage.sdk.jsapi.component.b bVar, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("actionData");
        q07 q07Var = new q07();
        q07Var.f407876d = 2;
        q07Var.f407877e = nVar.f70470m;
        q07Var.f407879g = 0;
        q07Var.f407880h = (int) x8.i1();
        q07Var.f407881i = 0;
        q07Var.f407882m = strOptString;
        q07Var.f407883n = nVar.i0().f258277r.f71036d + 1;
        q07Var.f407885p = n2.b(a3.f181960a);
        q07Var.f407884o = nVar.a0().f28806v;
        AppBrandStatObject appBrandStatObjectH1 = nVar.H1();
        q07Var.f407886q = appBrandStatObjectH1.f82713f;
        q07Var.f407888s = appBrandStatObjectH1.f82714g;
        q07Var.f407890u = appBrandStatObjectH1.f82711d;
        q07Var.f407891v = appBrandStatObjectH1.f82712e;
        q07Var.f407887r = appBrandStatObjectH1.f82715h;
        com.tencent.mm.plugin.appbrand.report.model.y yVarH = nVar.d0().getReporter().h();
        com.tencent.mm.plugin.appbrand.report.model.v vVarO = bVar != null ? yVarH.o(bVar) : yVarH.peek();
        String str = vVarO.f83020b;
        q07Var.f407878f = str;
        com.tencent.mm.plugin.appbrand.report.model.w wVar = vVarO.f83022d;
        q07Var.f407889t = wVar == null ? null : wVar.f83023a;
        q07Var.f407892w = yVarH.c(str) ? 1 : 0;
        m2.j("MicroMsg.JsApiReportRealtimeAction", "report(%s), path %s, appState %d, sessionId %s, scene %d, sceneNote %s, preScene %d, preSceneNote %s, usedState %d, referPath %s, isEntrance %d", nVar.f70470m, q07Var.f407878f, Integer.valueOf(q07Var.f407883n), q07Var.f407884o, Integer.valueOf(q07Var.f407886q), q07Var.f407888s, Integer.valueOf(q07Var.f407890u), q07Var.f407891v, Integer.valueOf(q07Var.f407887r), q07Var.f407889t, Integer.valueOf(q07Var.f407892w));
        ((com.tencent.mm.plugin.appbrand.report.a3) z2.f83342a.invoke()).a(q07Var);
    }
}
