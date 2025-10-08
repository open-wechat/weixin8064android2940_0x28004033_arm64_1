package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 587;
    private static final String NAME = "disableLocationUpdate";

    /* renamed from: g, reason: collision with root package name */
    public f1 f76644g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.AppBrand.JsApiDisableLocationUpdate", "disableLocationUpdate invoke", null);
        f1 f1Var = (f1) lVar.m(f1.class);
        this.f76644g = f1Var;
        if (f1Var == null) {
            m2.j("MicroMsg.AppBrand.JsApiDisableLocationUpdate", "fail:location update not enabled", null);
            lVar.a(i16, o("fail:location update not enabled"));
        } else {
            f1Var.f76630o = true;
            f1Var.k(2);
            lVar.a(i16, o("ok"));
        }
    }
}
