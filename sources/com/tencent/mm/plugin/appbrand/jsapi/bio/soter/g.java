package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 344;
    public static final String NAME = "checkIsSoterEnrolledInDevice";

    /* renamed from: h */
    public static Context f75433h;

    /* renamed from: g */
    public JsApiLuggageCheckBioEnrollment$GetIsEnrolledTask f75434g = null;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        int i17;
        f75433h = lVar.getF139119d();
        m2.j("MicroMsg.JsApiLuggageCheckBioEnrollment", "hy: subapp start do check is enrolled", null);
        String strOptString = jSONObject.optString("checkAuthMode");
        if ("fingerPrint".equals(strOptString)) {
            i17 = 1;
        } else if ("facial".equals(strOptString)) {
            i17 = 8;
        } else if ("speech".equals(strOptString)) {
            i17 = 2;
        } else {
            m2.e("MicroMsg.AppBrandSoterTranslateUtil", "hy: invalid item", null);
            i17 = 0;
        }
        this.f75434g = new JsApiLuggageCheckBioEnrollment$GetIsEnrolledTask(lVar, i16, i17, this);
        this.f75434g.d();
    }
}
