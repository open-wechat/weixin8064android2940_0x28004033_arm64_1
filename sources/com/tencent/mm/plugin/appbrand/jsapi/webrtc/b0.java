package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.graphics.Matrix;
import android.opengl.GLES20;
import com.tencent.mm.libmmwebrtc.MMGameSRBinding;
import com.tencent.mm.sdk.platformtools.m2;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.GlTextureFrameBuffer;
import org.webrtc.RendererCommon;
import org.webrtc.VideoFrame;
import org.webrtc.VideoFrameDrawer;

/* loaded from: classes8.dex */
public final class b0 implements EglRenderer.OnFrameInGLEnv {

    /* renamed from: a */
    public final /* synthetic */ boolean f78868a;

    /* renamed from: b */
    public final /* synthetic */ int f78869b;

    /* renamed from: c */
    public final /* synthetic */ e0 f78870c;

    public b0(boolean z16, int i16, e0 e0Var) {
        this.f78868a = z16;
        this.f78869b = i16;
        this.f78870c = e0Var;
    }

    @Override // org.webrtc.EglRenderer.OnFrameInGLEnv
    public boolean doOnDrawFrameWithEGL(EglBase eglBase, VideoFrame videoFrame, RendererCommon.GlDrawer drawer, VideoFrameDrawer videoFrameDrawer, Matrix matrix) {
        kotlin.jvm.internal.o.g(eglBase, "eglBase");
        kotlin.jvm.internal.o.g(drawer, "drawer");
        boolean z16 = this.f78868a;
        int i16 = this.f78869b;
        if (!z16) {
            e0.f78878v.put(Integer.valueOf(i16), 0);
            return false;
        }
        e0 e0Var = this.f78870c;
        if (((Boolean) ((oh5.n) e0Var.f78883n).getValue()).booleanValue() && ((Boolean) ((oh5.n) e0Var.f78884o).getValue()).booleanValue()) {
            if (videoFrame != null && videoFrameDrawer != null) {
                w wVar = e0.f78877u;
                m2.j("MicroMsg.JsApiUpdateWebRTCRendererViewWC", "johnjh jsapiwc postUpdateview | beigin set size", null);
                int rotatedWidth = videoFrame.getRotatedWidth();
                int rotatedHeight = videoFrame.getRotatedHeight();
                GlTextureFrameBuffer glTextureFrameBuffer = e0Var.f78889t;
                glTextureFrameBuffer.setSize(rotatedWidth, rotatedHeight);
                GLES20.glBindFramebuffer(36160, glTextureFrameBuffer.getFrameBufferId());
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, glTextureFrameBuffer.getTextureId(), 0);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16384);
                videoFrameDrawer.drawFrame(videoFrame, drawer, matrix, 0, 0, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glActiveTexture(33984);
                oh5.g gVar = e0Var.f78881i;
                GLES20.glBindTexture(3553, ((Number) ((oh5.n) gVar).getValue()).intValue());
                m2.j("MicroMsg.JsApiUpdateWebRTCRendererViewWC", "johnjh jsapiwc postUpdateview | beigin run sr", null);
                e0Var.f78879g = (videoFrame.getRotatedWidth() * 3) / 2;
                int rotatedHeight2 = (videoFrame.getRotatedHeight() * 3) / 2;
                e0Var.f78880h = rotatedHeight2;
                int i17 = e0Var.f78879g;
                int i18 = i17 % 8;
                if (i18 != 0) {
                    e0Var.f78879g = i17 - i18;
                }
                int i19 = rotatedHeight2 % 8;
                if (i19 != 0) {
                    e0Var.f78880h = rotatedHeight2 - i19;
                }
                m2.j("MicroMsg.JsApiUpdateWebRTCRendererViewWC", "johnjh out width : " + e0Var.f78879g + "height: " + e0Var.f78880h, null);
                e0Var.f78885p = ((MMGameSRBinding) ((oh5.n) e0Var.f78882m).getValue()).a(glTextureFrameBuffer.getTextureId(), videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), ((Number) ((oh5.n) gVar).getValue()).intValue(), e0Var.f78879g, e0Var.f78880h);
                StringBuilder sb6 = new StringBuilder("johnjh jsapiwc postUpdateview | after runsr, return :");
                sb6.append(e0Var.f78885p);
                m2.j("MicroMsg.JsApiUpdateWebRTCRendererViewWC", sb6.toString(), null);
                if (e0Var.f78885p) {
                    e0.f78878v.put(Integer.valueOf(i16), 1);
                } else {
                    e0.f78878v.put(Integer.valueOf(i16), -1);
                }
                drawer.drawRgb(((Number) ((oh5.n) gVar).getValue()).intValue(), e0Var.f78888s, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), 0, 0, eglBase.surfaceWidth(), eglBase.surfaceHeight());
                return e0Var.f78885p;
            }
            w wVar2 = e0.f78877u;
            m2.j("MicroMsg.JsApiUpdateWebRTCRendererViewWC", "johnjh jsapiwc postUpdateview | frame or framedrawer is null", null);
        }
        return false;
    }
}
