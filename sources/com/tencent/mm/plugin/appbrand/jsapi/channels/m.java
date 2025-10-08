package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class m extends com.tencent.mm.plugin.appbrand.jsapi.f implements com.tencent.mm.plugin.appbrand.jsapi.g {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public final void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
    }

    public abstract void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, JSONObject jSONObject2, int i16);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.g
    public final void i(oe invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        C(invokeContext.f77595b, invokeContext.f77596c, invokeContext.f77597d, invokeContext.f77598e);
    }
}
