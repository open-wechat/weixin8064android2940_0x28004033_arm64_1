package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1201;
    public static final String NAME = "openChannelsOrderCenter";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            m2.s("MicroMsg.Finder.JsApiOpenFinderOrderCenter", "invoke, env is null", null);
        } else if (jSONObject == null) {
            m2.s("MicroMsg.Finder.JsApiOpenFinderOrderCenter", "invoke, data is null", null);
        } else {
            new JsApiOpenFinderOrderCenter$OpenOrderCenter(t8Var, jSONObject, i16).d();
        }
    }
}
