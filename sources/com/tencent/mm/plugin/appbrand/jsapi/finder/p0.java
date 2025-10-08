package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1394;
    public static final String NAME = "shareFinderOrder";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            m2.s("MicroMsg.Finder.JsApiShareFinderOrder", "invoke, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.Finder.JsApiShareFinderOrder", "invoke, data is null", null);
            t8Var.a(i16, o("fail:data is null"));
        } else {
            m2.j("MicroMsg.Finder.JsApiShareFinderOrder", "invoke with params " + jSONObject, null);
            new JsApiShareFinderOrder$ShareFinderOrderTask(t8Var, jSONObject, i16).d();
        }
    }
}
