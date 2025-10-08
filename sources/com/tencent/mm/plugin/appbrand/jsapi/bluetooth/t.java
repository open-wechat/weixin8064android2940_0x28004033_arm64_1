package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class t extends e41.c {
    @Override // e41.c, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        super.A(yVar, jSONObject, i16);
        AppBrandRuntime runtime = yVar.getRuntime();
        if (runtime == null) {
            return;
        }
        h hVar = i.f75570b;
        s sVarC = hVar.c(runtime);
        if (sVarC != null) {
            s.s4(sVarC, false, 1, null);
        }
        hVar.b(runtime);
    }
}
