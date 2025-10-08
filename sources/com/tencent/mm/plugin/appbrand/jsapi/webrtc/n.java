package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n extends c41.f {
    public static final int CTRL_INDEX = 1118;
    public static final String NAME = "removeWebRTCRendererView";

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.getInt("viewId");
    }

    @Override // c41.f
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public boolean J(com.tencent.luggage.sdk.jsapi.component.b bVar, int i16, View view, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.service.c0 c0VarC1;
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var;
        m2.j("MicroMsg.JsApiRemoveWebRTCRendererView", "hy: try remove webrtc view " + i16, null);
        if (bVar == null || (c0VarC1 = ((h7) bVar).c1()) == null || (f139120e = c0VarC1.getF139120e()) == null || (f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)) == null) {
            return true;
        }
        f0Var.post(new m(view, jSONObject, bVar));
        return true;
    }
}
