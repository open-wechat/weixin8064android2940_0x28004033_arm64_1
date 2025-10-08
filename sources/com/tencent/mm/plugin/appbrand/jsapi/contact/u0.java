package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class u0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1213;
    public static final String NAME = "updateAppContact";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString(d4.COL_USERNAME);
        String strOptString2 = jSONObject.optString("appId");
        if (x8.K0(strOptString) && x8.K0(strOptString2)) {
            return;
        }
        com.tencent.mm.ipcinvoker.extension.l.a(a3.f181961b, new JsApiUpdateAppContact$UpdateWxaAttrsTaskParam(strOptString2, strOptString, x8.K0(strOptString)), r0.class, new t0(t8Var, i16, this));
    }
}
