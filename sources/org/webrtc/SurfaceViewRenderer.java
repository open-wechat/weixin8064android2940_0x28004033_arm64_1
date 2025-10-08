package org.webrtc;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.IRenderer;
import org.webrtc.RendererCommon;

/* loaded from: classes13.dex */
public class SurfaceViewRenderer extends SurfaceView implements SurfaceHolder.Callback, VideoSink, RendererCommon.RendererEvents, IRenderer {
    private static final String TAG = "SurfaceViewRenderer";
    private final SurfaceEglRenderer eglRenderer;
    private boolean enableFixedSize;
    private RendererCommon.RendererEvents rendererEvents;
    private final String resourceName;
    private int rotatedFrameHeight;
    private int rotatedFrameWidth;
    private int surfaceHeight;
    private int surfaceWidth;
    private final RendererCommon.VideoLayoutMeasure videoLayoutMeasure;

    /* renamed from: org.webrtc.SurfaceViewRenderer$1 */
    public class AnonymousClass1 implements EglRenderer.FrameListener {
        private final AtomicBoolean called = new AtomicBoolean(false);
        final /* synthetic */ IRenderer.OnCaptureListener val$onCaptureListener;

        public AnonymousClass1(IRenderer.OnCaptureListener onCaptureListener) {
            this.val$onCaptureListener = onCaptureListener;
        }

        public /* synthetic */ void lambda$onFrame$0(IRenderer.OnCaptureListener onCaptureListener, Bitmap bitmap) {
            SurfaceViewRenderer.this.removeFrameListener(this);
            onCaptureListener.onCapture(bitmap);
        }

        @Override // org.webrtc.EglRenderer.FrameListener
        public void onFrame(final Bitmap bitmap) {
            if (this.called.getAndSet(true)) {
                return;
            }
            SurfaceViewRenderer surfaceViewRenderer = SurfaceViewRenderer.this;
            final IRenderer.OnCaptureListener onCaptureListener = this.val$onCaptureListener;
            surfaceViewRenderer.postOrRun(new Runnable() { // from class: org.webrtc.SurfaceViewRenderer$1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321735d.lambda$onFrame$0(onCaptureListener, bitmap);
                }
            });
        }
    }

    public SurfaceViewRenderer(Context context) {
        super(context);
        this.videoLayoutMeasure = new RendererCommon.VideoLayoutMeasure();
        String resourceName = getResourceName();
        this.resourceName = resourceName;
        SurfaceEglRenderer surfaceEglRenderer = new SurfaceEglRenderer(resourceName);
        this.eglRenderer = surfaceEglRenderer;
        getHolder().addCallback(this);
        getHolder().addCallback(surfaceEglRenderer);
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
        updateSurfaceSize();
        requestLayout();
    }

    private void logD(String str) {
        Logging.d(TAG, this.resourceName + ": " + str);
    }

    public void postOrRun(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    private void updateSurfaceSize() {
        ThreadUtils.checkIsOnMainThread();
        if (!this.enableFixedSize || this.rotatedFrameWidth == 0 || this.rotatedFrameHeight == 0 || getWidth() == 0 || getHeight() == 0) {
            this.surfaceHeight = 0;
            this.surfaceWidth = 0;
            getHolder().setSizeFromLayout();
            return;
        }
        float width = getWidth() / getHeight();
        int i16 = this.rotatedFrameWidth;
        int i17 = this.rotatedFrameHeight;
        if (i16 / i17 > width) {
            i16 = (int) (i17 * width);
        } else {
            i17 = (int) (i16 / width);
        }
        int iMin = Math.min(getWidth(), i16);
        int iMin2 = Math.min(getHeight(), i17);
        logD("updateSurfaceSize. Layout size: " + getWidth() + "x" + getHeight() + ", frame size: " + this.rotatedFrameWidth + "x" + this.rotatedFrameHeight + ", requested surface size: " + iMin + "x" + iMin2 + ", old surface size: " + this.surfaceWidth + "x" + this.surfaceHeight);
        if (iMin == this.surfaceWidth && iMin2 == this.surfaceHeight) {
            return;
        }
        this.surfaceWidth = iMin;
        this.surfaceHeight = iMin2;
        getHolder().setFixedSize(iMin, iMin2);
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
        postOrRun(new Runnable() { // from class: org.webrtc.SurfaceViewRenderer$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f321732d.lambda$onFrameResolutionChanged$0(i19, i16);
            }
        });
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        ThreadUtils.checkIsOnMainThread();
        this.eglRenderer.setLayoutAspectRatio((i18 - i16) / (i19 - i17));
        updateSurfaceSize();
    }

    @Override // android.view.SurfaceView, android.view.View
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

    @Override // android.view.View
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
    public void requestCaptureOnce(IRenderer.OnCaptureListener onCaptureListener) {
        addFrameListener(new AnonymousClass1(onCaptureListener), 1.0f);
    }

    public void setEnableHardwareScaler(boolean z16) {
        ThreadUtils.checkIsOnMainThread();
        this.enableFixedSize = z16;
        updateSurfaceSize();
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

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        this.surfaceHeight = 0;
        this.surfaceWidth = 0;
        updateSurfaceSize();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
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

    public SurfaceViewRenderer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.videoLayoutMeasure = new RendererCommon.VideoLayoutMeasure();
        String resourceName = getResourceName();
        this.resourceName = resourceName;
        SurfaceEglRenderer surfaceEglRenderer = new SurfaceEglRenderer(resourceName);
        this.eglRenderer = surfaceEglRenderer;
        getHolder().addCallback(this);
        getHolder().addCallback(surfaceEglRenderer);
    }
}
