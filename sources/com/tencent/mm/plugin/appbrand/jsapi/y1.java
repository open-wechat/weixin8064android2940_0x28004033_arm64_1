package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y1 extends f {
    public static final int CTRL_INDEX = 435;
    public static final String NAME = "adDataReport";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String strOptString;
        AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(lVar.getAppId());
        if (appBrandStatObjectD != null) {
            strOptString = appBrandStatObjectD.f82713f + "," + appBrandStatObjectD.f82714g + "," + appBrandStatObjectD.f82711d + "," + appBrandStatObjectD.f82712e + "," + jSONObject.optString("adInfo");
        } else {
            strOptString = jSONObject.optString("adInfo");
        }
        com.tencent.mm.plugin.appbrand.report.model.f.a(15175, strOptString + "," + vn.w0.g(false), new x1(this, lVar, i16));
    }
}
