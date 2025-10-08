package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import java.util.HashMap;
import org.json.JSONObject;
import org.webrtc.GlTextureFrameBuffer;
import org.webrtc.IRenderer;
import org.webrtc.VideoSink;

/* loaded from: classes8.dex */
public final class e0 extends v {

    /* renamed from: u, reason: collision with root package name */
    public static final w f78877u = new w(null);

    /* renamed from: v, reason: collision with root package name */
    public static final HashMap f78878v = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public int f78879g;

    /* renamed from: h, reason: collision with root package name */
    public int f78880h;

    /* renamed from: p, reason: collision with root package name */
    public boolean f78885p;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f78881i = oh5.h.a(d0.f78873d);

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f78882m = oh5.h.a(new z(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f78883n = oh5.h.a(new y(this));

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f78884o = oh5.h.a(new x(this));

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f78886q = oh5.h.a(a0.f78867d);

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f78887r = oh5.h.a(c0.f78872d);

    /* renamed from: s, reason: collision with root package name */
    public final float[] f78888s = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: t, reason: collision with root package name */
    public final GlTextureFrameBuffer f78889t = new GlTextureFrameBuffer(NativeBitmapStruct.GLFormat.GL_RGBA);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webrtc.v
    public void M(com.tencent.mm.plugin.appbrand.jsapi.l appBrandComponent, VideoSink videoSink, i0 videoSinkErrCode, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(appBrandComponent, "appBrandComponent");
        kotlin.jvm.internal.o.g(videoSink, "videoSink");
        kotlin.jvm.internal.o.g(videoSinkErrCode, "videoSinkErrCode");
        super.M(appBrandComponent, videoSink, videoSinkErrCode, jSONObject);
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("useSR", false) : false;
        int iOptInt = jSONObject != null ? jSONObject.optInt("mediaStreamTrackId", -1) : -1;
        if (videoSink instanceof IRenderer) {
            IRenderer iRenderer = (IRenderer) videoSink;
            if (iRenderer.getFrameWithGLCallback() == null) {
                iRenderer.setFrameWithGLCallback(new b0(zOptBoolean, iOptInt, this));
            }
        }
    }
}
