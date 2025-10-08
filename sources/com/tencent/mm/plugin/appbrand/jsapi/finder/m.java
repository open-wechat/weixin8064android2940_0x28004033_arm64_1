package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "endorsementFinished";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.Finder.JsApiFinderEndorsementFinished", NAME, null);
        if (jSONObject == null) {
            t8Var.a(i16, "fail:data is null");
            return;
        }
        String strOptString = jSONObject.optString("finderUserName", "");
        if (x8.K0(strOptString)) {
            t8Var.a(i16, "fail:finderUserName is null");
        } else {
            new JsApiFinderEndorsementFinished$FinderUserPageTask(strOptString).d();
        }
    }
}
