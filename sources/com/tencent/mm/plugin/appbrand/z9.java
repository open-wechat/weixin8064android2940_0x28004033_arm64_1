package com.tencent.mm.plugin.appbrand;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z9 implements c41.k {
    @Override // c41.k
    public com.tencent.mm.plugin.appbrand.jsapi.t E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        if (lVar instanceof com.tencent.mm.plugin.appbrand.page.p5) {
            if (jSONObject != null && jSONObject.optInt("dest", 0) == 2) {
                return ((com.tencent.mm.plugin.appbrand.page.p5) lVar).d1();
            }
        }
        if (lVar instanceof com.tencent.mm.plugin.appbrand.jsapi.t) {
            return (com.tencent.mm.plugin.appbrand.jsapi.t) lVar;
        }
        if (!(lVar instanceof t8)) {
            return null;
        }
        if (jSONObject != null && jSONObject.optInt("dest", 0) == 3) {
            return ((com.tencent.mm.plugin.appbrand.service.c0) lVar).o0();
        }
        if (!(jSONObject != null && jSONObject.optInt("dest", 0) == 1)) {
            return ((com.tencent.mm.plugin.appbrand.service.c0) lVar).l0();
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        g11.r rVar = c0Var.V;
        if (rVar != null) {
            return rVar;
        }
        g11.r rVar2 = new g11.r(c0Var, c0Var.I0().f79171s2);
        c0Var.V = rVar2;
        return rVar2;
    }
}
