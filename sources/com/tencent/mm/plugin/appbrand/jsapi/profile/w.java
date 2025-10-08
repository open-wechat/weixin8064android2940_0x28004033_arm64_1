package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class w extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1190;
    private static final String NAME = "shareSpecificWxapp";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        String strOptString = jSONObject.optString(d4.COL_USERNAME);
        if (strOptString == null) {
            return;
        }
        boolean zHas = jSONObject.has("commentScore");
        int iOptInt = jSONObject.optInt("commentScore", -1);
        Bundle bundle = new Bundle();
        bundle.putString(d4.COL_USERNAME, strOptString);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, u.class, new q(this, strOptString, zHas, iOptInt, t8Var, i16));
    }
}
