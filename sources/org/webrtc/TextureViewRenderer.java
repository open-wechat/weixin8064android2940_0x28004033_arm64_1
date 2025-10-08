package org.webrtc;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.IRenderer;
import org.webrtc.RendererCommon;

/* loaded from: classes13.dex */
public class TextureViewRenderer extends TextureView implements TextureView.SurfaceTextureListener, VideoSink, RendererCommon.RendererEvents, IRenderer {
    private static final String TAG = "SurfaceViewRenderer";
    private final TextureEglRenderer eglRenderer;
    private RendererCommon.RendererEvents rendererEvents;
    private final String resourceName;
    private int rotatedFrameHeight;
    private int rotatedFrameWidth;
    private int surfaceHeight;
    private int surfaceWidth;
    private final RendererCommon.VideoLayoutMeasure videoLayoutMeasure;

    public TextureViewRenderer(Context context) {
        super(context);
        this.videoLayoutMeasure = new RendererCommon.VideoLayoutMeasure();
        String resourceName = getResourceName();
        this.resourceName = resourceName;
        this.eglRenderer = new TextureEglRenderer(resourceName);
        setSurfaceTextureListener(this);
    }

    private String getResourceName() {
        try {
            return getResources().getResourceEntryName(getId());
        } catch (Resources.NotFoundException unused) {
            return "";
        }
    }

    public /* synthetic */ void lambda$onFrameResolutionChanged$0(int i16, int i17) {
        this.rotatedFrameWidth = i16;
        this.rotatedFrameHeight = i17;
        requestLayout();
    }

    public /* synthetic */ void lambda$requestCaptureOnce$1(IRenderer.OnCaptureListener onCaptureListener) {
        onCaptureListener.onCapture(getBitmap());
    }

    private void logD(String str) {
        Logging.d(TAG, this.resourceName + ": " + str);
    }

    private void postOrRun(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    public void addFrameListener(EglRenderer.FrameListener frameListener, float f16, RendererCommon.GlDrawer glDrawer) {
        this.eglRenderer.addFrameListener(frameListener, f16, glDrawer);
    }

    public void clearImage() {
        this.eglRenderer.clearImage();
    }

    public void disableFpsReduction() {
        this.eglRenderer.disableFpsReduction();
    }

    @Override // org.webrtc.IRenderer
    public EglRenderer.OnFrameInGLEnv getFrameWithGLCallback() {
        return this.eglRenderer.getFrameWithGLCallback();
    }

    @Override // org.webrtc.IRenderer
    public void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents) {
        init(context, rendererEvents, EglBase.CONFIG_PLAIN, new GlRectDrawer());
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onFirstFrameRendered() {
        RendererCommon.RendererEvents rendererEvents = this.rendererEvents;
        if (rendererEvents != null) {
            rendererEvents.onFirstFrameRendered();
        }
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        this.eglRenderer.onFrame(videoFrame);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(final int i16, int i17, int i18) {
        RendererCommon.RendererEvents rendererEvents = this.rendererEvents;
        if (rendererEvents != null) {
            rendererEvents.onFrameResolutionChanged(i16, i17, i18);
        }
        final int i19 = (i18 == 0 || i18 == 180) ? i16 : i17;
        if (i18 == 0 || i18 == 180) {
            i16 = i17;
        }
        postOrRun(new Runnable() { // from class: org.webrtc.TextureViewRenderer$$b
            @Override // java.lang.Runnable
            public final void run() {
                this.f321744d.lambda$onFrameResolutionChanged$0(i19, i16);
            }
        });
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        ThreadUtils.checkIsOnMainThread();
        this.eglRenderer.setLayoutAspectRatio((i18 - i16) / (i19 - i17));
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        ThreadUtils.checkIsOnMainThread();
        Point pointMeasure = this.videoLayoutMeasure.measure(i16, i17, this.rotatedFrameWidth, this.rotatedFrameHeight);
        setMeasuredDimension(pointMeasure.x, pointMeasure.y);
        logD("onMeasure(). New size: " + pointMeasure.x + "x" + pointMeasure.y);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onRenderStats(PerformanceStatistics performanceStatistics) {
        RendererCommon.RendererEvents rendererEvents = this.rendererEvents;
        if (rendererEvents != null) {
            rendererEvents.onRenderStats(performanceStatistics);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        ThreadUtils.checkIsOnMainThread();
        this.surfaceHeight = 0;
        this.surfaceWidth = 0;
        this.eglRenderer.onSurfaceTextureAvailable(surfaceTexture, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.eglRenderer.onSurfaceTextureDestroyed(surfaceTexture);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.eglRenderer.onSurfaceTextureSizeChanged(surfaceTexture, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.eglRenderer.onSurfaceTextureUpdated(surfaceTexture);
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i16) {
        super.onVisibilityChanged(view, i16);
        this.eglRenderer.onViewVisibilityChange(i16);
    }

    public void pauseVideo() {
        this.eglRenderer.pauseVideo();
    }

    public void release() {
        this.eglRenderer.release();
    }

    public void removeFrameListener(EglRenderer.FrameListener frameListener) {
        this.eglRenderer.removeFrameListener(frameListener);
    }

    @Override // org.webrtc.IRenderer
    public void requestCaptureOnce(final IRenderer.OnCaptureListener onCaptureListener) {
        post(new Runnable() { // from class: org.webrtc.TextureViewRenderer$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f321742d.lambda$requestCaptureOnce$1(onCaptureListener);
            }
        });
    }

    public void setFpsReduction(float f16) {
        this.eglRenderer.setFpsReduction(f16);
    }

    @Override // org.webrtc.IRenderer
    public void setFrameWithGLCallback(EglRenderer.OnFrameInGLEnv onFrameInGLEnv) {
        this.eglRenderer.setFrameWithGLCallback(onFrameInGLEnv);
    }

    public void setMirror(boolean z16) {
        this.eglRenderer.setMirror(z16);
    }

    public void setScalingType(RendererCommon.ScalingType scalingType) {
        ThreadUtils.checkIsOnMainThread();
        this.videoLayoutMeasure.setScalingType(scalingType);
        requestLayout();
    }

    public void addFrameListener(EglRenderer.FrameListener frameListener, float f16) {
        this.eglRenderer.addFrameListener(frameListener, f16);
    }

    @Override // org.webrtc.IRenderer
    public void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        ThreadUtils.checkIsOnMainThread();
        this.rendererEvents = rendererEvents;
        this.rotatedFrameWidth = 0;
        this.rotatedFrameHeight = 0;
        this.eglRenderer.init(context, this, iArr, glDrawer);
    }

    public void setScalingType(RendererCommon.ScalingType scalingType, RendererCommon.ScalingType scalingType2) {
        ThreadUtils.checkIsOnMainThread();
        this.videoLayoutMeasure.setScalingType(scalingType, scalingType2);
        requestLayout();
    }

    public TextureViewRenderer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.videoLayoutMeasure = new RendererCommon.VideoLayoutMeasure();
        String resourceName = getResourceName();
        this.resourceName = resourceName;
        this.eglRenderer = new TextureEglRenderer(resourceName);
        setSurfaceTextureListener(this);
    }
}
