package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1275;
    public static final String NAME = "showLiveToast";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            m2.s("MicroMsg.Finder.JsApiShowFinderLiveToast", "invoke, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.Finder.JsApiShowFinderLiveToast", "invoke, data is null", null);
            t8Var.a(i16, o("fail:data is null"));
            return;
        }
        m2.j("MicroMsg.Finder.JsApiShowFinderLiveToast", "JsApiShowFinderLiveToast json:" + jSONObject, null);
        String strOptString = jSONObject.optString("toastContent");
        jSONObject.optInt("duration");
        String strOptString2 = jSONObject.optString("icon");
        if (t8Var.getF139119d() != null) {
            x3.h(new d1(strOptString2, t8Var, strOptString, jSONObject));
        }
    }
}
