package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import org.webrtc.VideoSink;

/* loaded from: classes8.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f78930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f78931e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f78932f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f78933g;

    public u(View view, JSONObject jSONObject, com.tencent.luggage.sdk.jsapi.component.b bVar, v vVar) {
        this.f78930d = view;
        this.f78931e = jSONObject;
        this.f78932f = bVar;
        this.f78933g = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0VarA;
        KeyEvent.Callback callback = this.f78930d;
        kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.webrtc.IWebRTCVideoSinkProvider");
        VideoSink videoSink = ((c) ((b) callback)).f78871d;
        if (videoSink != null) {
            k0 k0Var = k0.f78919a;
            j0 j0Var = j0.f78912d;
            JSONObject jSONObject = this.f78931e;
            com.tencent.luggage.sdk.jsapi.component.b bVar = this.f78932f;
            i0VarA = k0Var.a(jSONObject, videoSink, bVar, j0Var);
            m2.j("MicroMsg.JsApiUpdateWebRTCRendererView", "hy: webrtc update webrtc video sink with errcode " + i0VarA, null);
            this.f78933g.M(bVar, videoSink, i0VarA, jSONObject);
        } else {
            i0VarA = null;
        }
        m2.j("MicroMsg.JsApiUpdateWebRTCRendererView", "hy: webrtc remove result is " + i0VarA, null);
    }
}
