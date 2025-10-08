package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import org.webrtc.VideoSink;

/* loaded from: classes8.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f78921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f78922e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f78923f;

    public m(View view, JSONObject jSONObject, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f78921d = view;
        this.f78922e = jSONObject;
        this.f78923f = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0VarA;
        KeyEvent.Callback callback = this.f78921d;
        kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.webrtc.IWebRTCVideoSinkProvider");
        VideoSink videoSink = ((c) ((b) callback)).f78871d;
        if (videoSink != null) {
            i0VarA = k0.f78919a.a(this.f78922e, videoSink, this.f78923f, j0.f78913e);
            m2.j("MicroMsg.JsApiRemoveWebRTCRendererView", "hy: webrtc update webrtc video sink with errcode " + i0VarA, null);
        } else {
            i0VarA = null;
        }
        m2.j("MicroMsg.JsApiRemoveWebRTCRendererView", "hy: webrtc remove result is " + i0VarA, null);
    }
}
