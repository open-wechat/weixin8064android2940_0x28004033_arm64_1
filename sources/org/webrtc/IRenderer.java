package org.webrtc;

import android.graphics.Bitmap;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.RendererCommon;

/* loaded from: classes8.dex */
public interface IRenderer {

    public interface OnCaptureListener {
        void onCapture(Bitmap bitmap);
    }

    EglRenderer.OnFrameInGLEnv getFrameWithGLCallback();

    void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents);

    void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents, int[] iArr, RendererCommon.GlDrawer glDrawer);

    void requestCaptureOnce(OnCaptureListener onCaptureListener);

    void setFrameWithGLCallback(EglRenderer.OnFrameInGLEnv onFrameInGLEnv);
}
