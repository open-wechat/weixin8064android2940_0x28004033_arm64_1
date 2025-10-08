package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import org.webrtc.VideoSink;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f78890d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f78891e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f78892f;

    public f(View view, JSONObject jSONObject, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f78890d = view;
        this.f78891e = jSONObject;
        this.f78892f = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0VarA;
        KeyEvent.Callback callback = this.f78890d;
        kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.webrtc.IWebRTCVideoSinkProvider");
        VideoSink videoSink = ((c) ((b) callback)).f78871d;
        if (videoSink != null) {
            i0VarA = k0.f78919a.a(this.f78891e, videoSink, this.f78892f, j0.f78912d);
            m2.j("MicroMsg.JsApiInsertWebRTCRendererView", "hy: webrtc update webrtc video sink with errcode " + i0VarA, null);
        } else {
            i0VarA = null;
        }
        m2.j("MicroMsg.JsApiInsertWebRTCRendererView", "hy: webrtc add result is " + i0VarA, null);
    }
}
