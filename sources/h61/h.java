package h61;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.c0;
import e65.q;
import org.json.JSONObject;
import wq4.g44;
import wq4.ve5;
import wq4.we5;

/* loaded from: classes8.dex */
public final class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 245;
    private static final String NAME = "reportPageData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        x xVar = (x) lVar;
        AppBrandInitConfigLU appBrandInitConfigLUA0 = xVar.I0().a0();
        AppBrandSysConfigLU appBrandSysConfigLUI0 = xVar.I0().i0();
        AppBrandStatObject appBrandStatObjectH1 = xVar.I0().H1();
        String appId = xVar.getAppId();
        ve5 ve5Var = new ve5();
        g44 g44Var = new g44();
        ve5Var.f412455d = g44Var;
        if (appBrandSysConfigLUI0 != null) {
            g44Var.f399610d = appBrandSysConfigLUI0.f258267e;
            g44Var.f399611e = appBrandInitConfigLUA0.f28810x;
            g44Var.f399612f = appBrandSysConfigLUI0.f258277r.f71036d;
            ve5Var.f412455d.f399613g = appBrandSysConfigLUI0.f258277r.pkgVersion;
            ICommLibReader iCommLibReaderZ = xVar.z();
            if (iCommLibReaderZ != null) {
                ve5Var.f412455d.f399618o = iCommLibReaderZ.i();
            }
        }
        if (appBrandStatObjectH1 != null) {
            g44 g44Var2 = ve5Var.f412455d;
            g44Var2.f399614h = appBrandStatObjectH1.f82713f;
            g44Var2.f399615i = appBrandStatObjectH1.f82711d;
        }
        ve5Var.f412455d.f399616m = 1;
        h7 h7VarL0 = ((c0) xVar).l0();
        if (h7VarL0 != null) {
            ve5Var.f412455d.f399617n = h7VarL0.e1();
        }
        ve5Var.f412456e = jSONObject.toString();
        ((q) ((com.tencent.mm.plugin.appbrand.networking.c0) xVar.B(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxabusiness/reportwxaappexpose", appId, ve5Var, we5.class).u(new g(this, xVar, i16, appId))).p(new f(this, xVar, i16));
    }
}
