package com.tencent.mm.plugin.appbrand;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y9 implements c41.k {
    @Override // c41.k
    public com.tencent.mm.plugin.appbrand.jsapi.t E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        if (lVar instanceof com.tencent.mm.plugin.appbrand.jsapi.t) {
            return (com.tencent.mm.plugin.appbrand.jsapi.t) lVar;
        }
        if (!(lVar instanceof t8)) {
            return null;
        }
        boolean z16 = false;
        if (jSONObject != null && jSONObject.optInt("dest", 0) == 3) {
            z16 = true;
        }
        return z16 ? ((t8) lVar).o0() : ((t8) lVar).l0();
    }
}
