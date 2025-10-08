package com.tencent.mm.plugin.appbrand.trade;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.launching.e9;
import com.tencent.mm.plugin.appbrand.launching.g9;
import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes8.dex */
final class e implements com.tencent.mm.ipcinvoker.j {
    private e() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IPCVoid iPCVoid;
        IPCString iPCString = (IPCString) obj;
        m2.j("MicroMsg.AppBrandThirdBusiTipsManager", "run UpdateWxaLaunchInfoTask", null);
        try {
            g9 g9Var = new g9();
            g9Var.field_appId = iPCString.f64406d;
            e9 e9VarCa = h9.Ca();
            if (e9VarCa != null) {
                if (e9VarCa.get(g9Var, "appId")) {
                    m2.j("MicroMsg.AppBrandThirdBusiTipsManager", "get showThirdBusiTips success showThirdBusiTips:%b", Boolean.valueOf(g9Var.field_showThirdBusiTips));
                    g9Var.field_showThirdBusiTips = false;
                    if (e9VarCa.update(g9Var, "appId")) {
                        m2.j("MicroMsg.AppBrandThirdBusiTipsManager", "update showThirdBusiTips false success", null);
                    }
                }
                if (rVar == null) {
                    return;
                } else {
                    iPCVoid = new IPCVoid();
                }
            } else if (rVar == null) {
                return;
            } else {
                iPCVoid = new IPCVoid();
            }
        } catch (Exception unused) {
            if (rVar == null) {
                return;
            } else {
                iPCVoid = new IPCVoid();
            }
        } catch (Throwable th6) {
            if (rVar != null) {
                rVar.a(new IPCVoid());
            }
            throw th6;
        }
        rVar.a(iPCVoid);
    }
}
