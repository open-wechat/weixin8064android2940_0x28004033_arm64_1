package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import org.webrtc.VideoSink;

/* loaded from: classes8.dex */
public class v extends c41.h {
    public static final int CTRL_INDEX = 1119;
    public static final String NAME = "updateWebRTCRendererView";

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.getInt("viewId");
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.service.c0 c0VarC1;
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var;
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) tVar;
        m2.j("MicroMsg.JsApiUpdateWebRTCRendererView", "hy: try update webrtc view " + i16, null);
        if (bVar == null || (c0VarC1 = ((h7) bVar).c1()) == null || (f139120e = c0VarC1.getF139120e()) == null || (f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)) == null) {
            return true;
        }
        f0Var.post(new u(view, jSONObject, bVar, this));
        return true;
    }

    public void M(com.tencent.mm.plugin.appbrand.jsapi.l appBrandComponent, VideoSink videoSink, i0 videoSinkErrCode, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(appBrandComponent, "appBrandComponent");
        kotlin.jvm.internal.o.g(videoSink, "videoSink");
        kotlin.jvm.internal.o.g(videoSinkErrCode, "videoSinkErrCode");
    }
}
