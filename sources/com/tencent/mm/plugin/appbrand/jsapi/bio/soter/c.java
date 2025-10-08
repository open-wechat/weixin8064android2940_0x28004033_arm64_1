package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 344;
    public static final String NAME = "checkIsSoterEnrolledInDevice";

    /* renamed from: g */
    public JsApiCheckBioEnrollment$GetIsEnrolledTask f75431g = null;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiCheckBioEnrollment", "hy: subapp start do check is enrolled", null);
        this.f75431g = new JsApiCheckBioEnrollment$GetIsEnrolledTask(lVar, i16, a.a(jSONObject.optString("checkAuthMode")), this);
        this.f75431g.d();
    }
}
