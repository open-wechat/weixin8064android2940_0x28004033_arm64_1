package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k extends i {
    private static final int CTRL_INDEX = 587;
    private static final String NAME = "disableLocationUpdate";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.i, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void A(t8 t8Var, JSONObject jSONObject, int i16) {
        super.A(t8Var, jSONObject, i16);
        f1 f1Var = this.f76644g;
        if (f1Var instanceof g1) {
            ((g1) f1Var).r(t8Var.getRuntime());
        } else {
            m2.s("MicroMsg.AppBrand.JsApiDisableLocationUpdateWxa", "state manager not RuntimeLocationUpdateStateManagerWxa", null);
            t8Var.a(i16, o("fail:system error"));
        }
    }
}
