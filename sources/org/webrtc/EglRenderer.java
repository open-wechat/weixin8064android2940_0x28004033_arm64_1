package org.webrtc;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.wcdb.core.Database;
import ie0.a;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import je0.c;
import org.webrtc.EglBase;
import org.webrtc.GlUtil;
import org.webrtc.RendererCommon;

/* loaded from: classes13.dex */
public abstract class EglRenderer implements VideoSink {
    private static final long LOG_INTERVAL_SEC = 4;
    private static final String TAG = "EglRenderer";
    private byte _hellAccFlag_;
    private final GlTextureFrameBuffer bitmapTextureFramebuffer;
    private final PerformanceStatistics currentStats;
    private final PerformanceInspector detailedPerformanceInspector;
    private final Matrix drawMatrix;
    private RendererCommon.GlDrawer drawer;
    private EglBase eglBase;
    private final EglSurfaceCreation eglSurfaceCreationRunnable;
    private volatile ErrorCallback errorCallback;
    private final Object fpsReductionLock;
    private final VideoFrameDrawer frameDrawer;
    private final ArrayList<FrameListenerAndParams> frameListeners;
    private final Object frameLock;
    private final Object handlerLock;
    private float layoutAspectRatio;
    private final Object layoutLock;
    private final Runnable logStatisticsRunnable;
    private OnFrameInGLEnv mFrameWithGLCallback;
    private long minRenderPeriodNs;
    private boolean mirrorHorizontally;
    private boolean mirrorVertically;
    protected final String name;
    private long nextFrameTimeNs;
    private VideoFrame pendingFrame;
    private Handler renderThreadHandler;
    private boolean usePresentationTimeStamp;

    public class EglSurfaceCreation implements Runnable {
        private Object surface;

        private EglSurfaceCreation() {
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            if (this.surface != null && EglRenderer.this.eglBase != null && !EglRenderer.this.eglBase.hasSurface()) {
                Object obj = this.surface;
                if (obj instanceof Surface) {
                    EglRenderer.this.eglBase.createSurface((Surface) this.surface);
                } else {
                    if (!(obj instanceof SurfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.surface);
                    }
                    EglRenderer.this.eglBase.createSurface((SurfaceTexture) this.surface);
                }
                EglRenderer.this.eglBase.makeCurrent();
                GLES20.glPixelStorei(3317, 1);
            }
        }

        public synchronized void setSurface(Object obj) {
            this.surface = obj;
        }
    }

    public interface ErrorCallback {
        void onGlOutOfMemory();
    }

    public interface FrameListener {
        void onFrame(Bitmap bitmap);
    }

    public static class FrameListenerAndParams {
        public final boolean applyFpsReduction;
        public final RendererCommon.GlDrawer drawer;
        public final FrameListener listener;
        public final float scale;

        public FrameListenerAndParams(FrameListener frameListener, float f16, RendererCommon.GlDrawer glDrawer, boolean z16) {
            this.listener = frameListener;
            this.scale = f16;
            this.drawer = glDrawer;
            this.applyFpsReduction = z16;
        }
    }

    public static class HandlerWithExceptionCallback extends Handler {
        private final Runnable exceptionCallback;

        public HandlerWithExceptionCallback(Looper looper, Runnable runnable) {
            super(looper);
            this.exceptionCallback = runnable;
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) throws Exception {
            try {
                super.dispatchMessage(message);
            } catch (Exception e16) {
                Logging.e(EglRenderer.TAG, "Exception on EglRenderer thread", e16);
                this.exceptionCallback.run();
                throw e16;
            }
        }
    }

    public interface OnFrameInGLEnv {
        boolean doOnDrawFrameWithEGL(EglBase eglBase, VideoFrame videoFrame, RendererCommon.GlDrawer glDrawer, VideoFrameDrawer videoFrameDrawer, Matrix matrix);
    }

    public EglRenderer(String str) {
        this(str, new VideoFrameDrawer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: clearSurfaceOnRenderThread, reason: merged with bridge method [inline-methods] */
    public void lambda$clearImage$6(float f16, float f17, float f18, float f19) {
        EglBase eglBase = this.eglBase;
        if (eglBase == null || !eglBase.hasSurface()) {
            return;
        }
        logD("clearSurface");
        GLES20.glClearColor(f16, f17, f18, f19);
        GLES20.glClear(16384);
        this.eglBase.swapBuffers();
    }

    private void createEglSurfaceInternal(Object obj) {
        this.eglSurfaceCreationRunnable.setSurface(obj);
        postToRenderThread(this.eglSurfaceCreationRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addFrameListener$3(RendererCommon.GlDrawer glDrawer, FrameListener frameListener, float f16, boolean z16) {
        if (glDrawer == null) {
            glDrawer = this.drawer;
        }
        this.frameListeners.add(new FrameListenerAndParams(frameListener, f16, glDrawer, z16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(EglBase.Context context, int[] iArr) {
        if (context == null) {
            logD("EglBase10.create context");
            this.eglBase = EglBase.EglBaseStatic.createEgl10(iArr);
        } else {
            logD("EglBase.create shared context");
            this.eglBase = EglBase.EglBaseStatic.create(context, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$1(CountDownLatch countDownLatch) {
        synchronized (EglBase.lock) {
            GLES20.glUseProgram(0);
        }
        RendererCommon.GlDrawer glDrawer = this.drawer;
        if (glDrawer != null) {
            glDrawer.release();
            this.drawer = null;
        }
        this.frameDrawer.release();
        this.bitmapTextureFramebuffer.release();
        if (this.eglBase != null) {
            logD("eglBase detach and release.");
            this.eglBase.detachCurrent();
            this.eglBase.release();
            this.eglBase = null;
        }
        this.frameListeners.clear();
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2(Looper looper) {
        logD("Quitting render thread.");
        looper.quit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseEglSurface$5(Runnable runnable) {
        EglBase eglBase = this.eglBase;
        if (eglBase != null) {
            eglBase.detachCurrent();
            this.eglBase.releaseSurface();
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeFrameListener$4(CountDownLatch countDownLatch, FrameListener frameListener) {
        countDownLatch.countDown();
        Iterator<FrameListenerAndParams> it = this.frameListeners.iterator();
        while (it.hasNext()) {
            if (it.next().listener == frameListener) {
                it.remove();
            }
        }
    }

    private void logD(String str) {
        Logging.d(TAG, this.name + str);
    }

    private void logE(String str, Throwable th6) {
        Logging.e(TAG, this.name + str, th6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logStatistics() {
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        long jNanoTime = System.nanoTime();
        synchronized (this.currentStats) {
            PerformanceStatistics performanceStatistics = this.currentStats;
            long j16 = jNanoTime - performanceStatistics.statisticsStartTimeNs;
            if (j16 > 0 && (this.minRenderPeriodNs != Database.DictDefaultMatchValue || performanceStatistics.framesReceived != 0)) {
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                performanceStatistics.duration = timeUnit.toMillis(j16);
                this.currentStats.renderFps = (r6.framesRendered * TimeUnit.SECONDS.toNanos(1L)) / j16;
                PerformanceStatistics performanceStatistics2 = this.currentStats;
                int i16 = performanceStatistics2.framesRendered;
                performanceStatistics2.averageRenderTime = i16 > 0 ? timeUnit.toMicros(performanceStatistics2.renderTimeNs / i16) : 0L;
                PerformanceStatistics performanceStatistics3 = this.currentStats;
                int i17 = performanceStatistics3.framesRendered;
                performanceStatistics3.averageSwapBufferTime = i17 > 0 ? timeUnit.toMicros(performanceStatistics3.renderSwapBufferTimeNs / i17) : 0L;
                logD("Duration: " + this.currentStats.duration + " ms. Frames received: " + this.currentStats.framesReceived + ". Dropped: " + this.currentStats.framesDropped + ". Rendered: " + this.currentStats.framesRendered + ". Render fps: " + decimalFormat.format(this.currentStats.renderFps) + ". Average render time: " + this.currentStats.averageRenderTime + " us. Average swapBuffer time: " + this.currentStats.averageSwapBufferTime + " us.");
                this.detailedPerformanceInspector.flush(this.currentStats);
                onRenderStats(new PerformanceStatistics(this.currentStats));
                this.currentStats.resetStatistics(jNanoTime);
            }
        }
    }

    private void logW(String str) {
        Logging.w(TAG, this.name + str);
    }

    private void notifyCallbacks(VideoFrame videoFrame, boolean z16) {
        if (this.frameListeners.isEmpty()) {
            return;
        }
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        this.drawMatrix.preScale(this.mirrorHorizontally ? -1.0f : 1.0f, this.mirrorVertically ? -1.0f : 1.0f);
        this.drawMatrix.preScale(1.0f, -1.0f);
        this.drawMatrix.preTranslate(-0.5f, -0.5f);
        Iterator<FrameListenerAndParams> it = this.frameListeners.iterator();
        while (it.hasNext()) {
            FrameListenerAndParams next = it.next();
            if (z16 || !next.applyFpsReduction) {
                it.remove();
                int rotatedWidth = (int) (next.scale * videoFrame.getRotatedWidth());
                int rotatedHeight = (int) (next.scale * videoFrame.getRotatedHeight());
                if (rotatedWidth == 0 || rotatedHeight == 0) {
                    next.listener.onFrame(null);
                } else {
                    this.bitmapTextureFramebuffer.setSize(rotatedWidth, rotatedHeight);
                    GLES20.glBindFramebuffer(36160, this.bitmapTextureFramebuffer.getFrameBufferId());
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.bitmapTextureFramebuffer.getTextureId(), 0);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    this.frameDrawer.drawFrame(videoFrame, next.drawer, this.drawMatrix, 0, 0, rotatedWidth, rotatedHeight);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(rotatedWidth * rotatedHeight * 4);
                    GLES20.glViewport(0, 0, rotatedWidth, rotatedHeight);
                    GLES20.glReadPixels(0, 0, rotatedWidth, rotatedHeight, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, byteBufferAllocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    GlUtil.checkNoGLES2Error("EglRenderer.notifyCallbacks");
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(config);
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Integer.valueOf(rotatedHeight));
                    arrayList.add(Integer.valueOf(rotatedWidth));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    a.d(obj, arrayList.toArray(), "org/webrtc/EglRenderer", "notifyCallbacks", "(Lorg/webrtc/VideoFrame;Z)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                    a.e(obj, bitmapCreateBitmap, "org/webrtc/EglRenderer", "notifyCallbacks", "(Lorg/webrtc/VideoFrame;Z)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                    next.listener.onFrame(bitmapCreateBitmap);
                }
            }
        }
    }

    private void postToRenderThread(Runnable runnable) {
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler != null) {
                handler.post(runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderFrameOnRenderThread() {
        boolean z16;
        float f16;
        float f17;
        float f18;
        synchronized (this.frameLock) {
            VideoFrame videoFrame = this.pendingFrame;
            if (videoFrame == null) {
                return;
            }
            this.pendingFrame = null;
            EglBase eglBase = this.eglBase;
            if (eglBase == null || !eglBase.hasSurface()) {
                logD("Dropping frame - No surface");
                return;
            }
            synchronized (this.fpsReductionLock) {
                long j16 = this.minRenderPeriodNs;
                if (j16 != Database.DictDefaultMatchValue) {
                    if (j16 > 0) {
                        long jNanoTime = System.nanoTime();
                        long j17 = this.nextFrameTimeNs;
                        if (jNanoTime < j17) {
                            logD("Skipping frame rendering - fps reduction is active.");
                            z16 = false;
                        } else {
                            long j18 = j17 + this.minRenderPeriodNs;
                            this.nextFrameTimeNs = j18;
                            this.nextFrameTimeNs = Math.max(j18, jNanoTime);
                        }
                    }
                    z16 = true;
                } else {
                    z16 = false;
                }
            }
            long jNanoTime2 = System.nanoTime();
            float rotatedWidth = videoFrame.getRotatedWidth() / videoFrame.getRotatedHeight();
            synchronized (this.layoutLock) {
                f16 = this.layoutAspectRatio;
                if (f16 == 0.0f) {
                    f16 = rotatedWidth;
                }
            }
            if (rotatedWidth > f16) {
                f18 = f16 / rotatedWidth;
                f17 = 1.0f;
            } else {
                f17 = rotatedWidth / f16;
                f18 = 1.0f;
            }
            this.drawMatrix.reset();
            this.drawMatrix.preTranslate(0.5f, 0.5f);
            this.drawMatrix.preScale(this.mirrorHorizontally ? -1.0f : 1.0f, this.mirrorVertically ? -1.0f : 1.0f);
            this.drawMatrix.preScale(f18, f17);
            this.drawMatrix.preTranslate(-0.5f, -0.5f);
            try {
                if (z16) {
                    try {
                        if (!this.mFrameWithGLCallback.doOnDrawFrameWithEGL(this.eglBase, videoFrame, this.drawer, this.frameDrawer, this.drawMatrix)) {
                            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                            GLES20.glClear(16384);
                            this.frameDrawer.drawFrame(videoFrame, this.drawer, this.drawMatrix, 0, 0, this.eglBase.surfaceWidth(), this.eglBase.surfaceHeight());
                        }
                        long jNanoTime3 = System.nanoTime();
                        if (this.usePresentationTimeStamp) {
                            this.eglBase.swapBuffers(videoFrame.getTimestampNs());
                        } else {
                            this.eglBase.swapBuffers();
                        }
                        long jNanoTime4 = System.nanoTime();
                        synchronized (this.currentStats) {
                            PerformanceStatistics performanceStatistics = this.currentStats;
                            performanceStatistics.framesRendered++;
                            performanceStatistics.renderTimeNs += jNanoTime4 - jNanoTime2;
                            performanceStatistics.renderSwapBufferTimeNs += jNanoTime4 - jNanoTime3;
                        }
                        notifyCallbacks(videoFrame, z16);
                    } catch (GlUtil.GlOutOfMemoryException e16) {
                        logE("Error while drawing frame", e16);
                        ErrorCallback errorCallback = this.errorCallback;
                        if (errorCallback != null) {
                            errorCallback.onGlOutOfMemory();
                        }
                        this.drawer.release();
                        this.frameDrawer.release();
                        this.bitmapTextureFramebuffer.release();
                    }
                } else {
                    notifyCallbacks(videoFrame, z16);
                }
            } finally {
                videoFrame.release();
            }
        }
    }

    public void addFrameListener(FrameListener frameListener, float f16) {
        addFrameListener(frameListener, f16, null, false);
    }

    public void clearImage() {
        clearImage(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void createEglSurface(Surface surface) {
        createEglSurfaceInternal(surface);
    }

    public void disableFpsReduction() {
        setFpsReduction(Float.POSITIVE_INFINITY);
    }

    public OnFrameInGLEnv getFrameWithGLCallback() {
        return this.mFrameWithGLCallback;
    }

    public void init(final EglBase.Context context, final int[] iArr, RendererCommon.GlDrawer glDrawer, boolean z16) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                throw new IllegalStateException(this.name + "Already initialized");
            }
            logD("Initializing EglRenderer");
            this.drawer = glDrawer;
            this.usePresentationTimeStamp = z16;
            HandlerThread handlerThread = new HandlerThread(this.name + TAG);
            handlerThread.start();
            HandlerWithExceptionCallback handlerWithExceptionCallback = new HandlerWithExceptionCallback(handlerThread.getLooper(), new Runnable() { // from class: org.webrtc.EglRenderer.2
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (EglRenderer.this.handlerLock) {
                        EglRenderer.this.renderThreadHandler = null;
                    }
                }
            });
            this.renderThreadHandler = handlerWithExceptionCallback;
            ThreadUtils.invokeAtFrontUninterruptibly(handlerWithExceptionCallback, new Runnable() { // from class: org.webrtc.EglRenderer$$h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321707d.lambda$init$0(context, iArr);
                }
            });
            this.renderThreadHandler.post(this.eglSurfaceCreationRunnable);
            this.currentStats.resetStatistics(System.nanoTime());
            this.renderThreadHandler.postDelayed(this.logStatisticsRunnable, TimeUnit.SECONDS.toMillis(4L));
        }
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        boolean z16;
        synchronized (this.currentStats) {
            this.detailedPerformanceInspector.notifyAnimationFrameStart();
            this.currentStats.framesReceived++;
        }
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler == null) {
                logD("Dropping frame - Not initialized or already released.");
                return;
            }
            synchronized (this.frameLock) {
                VideoFrame videoFrame2 = this.pendingFrame;
                z16 = videoFrame2 != null;
                if (z16) {
                    videoFrame2.release();
                }
                this.pendingFrame = videoFrame;
                videoFrame.retain();
                this.renderThreadHandler.post(new Runnable() { // from class: org.webrtc.EglRenderer$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f321687d.renderFrameOnRenderThread();
                    }
                });
            }
            if (z16) {
                synchronized (this.currentStats) {
                    this.currentStats.framesDropped++;
                }
            }
        }
    }

    public abstract void onRenderStats(PerformanceStatistics performanceStatistics);

    public void onViewVisibilityChange(int i16) {
        if (i16 == 4 || i16 == 8) {
            this.detailedPerformanceInspector.onBackground();
        }
    }

    public void pauseVideo() {
        setFpsReduction(0.0f);
    }

    public void printStackTrace() {
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            Thread thread = handler == null ? null : handler.getLooper().getThread();
            if (thread != null) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace.length > 0) {
                    logW("EglRenderer stack trace:");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        logW(stackTraceElement.toString());
                    }
                }
            }
        }
    }

    public void release() {
        logD("Releasing.");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler == null) {
                logD("Already released");
                return;
            }
            handler.removeCallbacks(this.logStatisticsRunnable);
            this.renderThreadHandler.postAtFrontOfQueue(new Runnable() { // from class: org.webrtc.EglRenderer$$c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321691d.lambda$release$1(countDownLatch);
                }
            });
            final Looper looper = this.renderThreadHandler.getLooper();
            this.renderThreadHandler.post(new Runnable() { // from class: org.webrtc.EglRenderer$$d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321693d.lambda$release$2(looper);
                }
            });
            this.renderThreadHandler = null;
            ThreadUtils.awaitUninterruptibly(countDownLatch);
            synchronized (this.frameLock) {
                VideoFrame videoFrame = this.pendingFrame;
                if (videoFrame != null) {
                    videoFrame.release();
                    this.pendingFrame = null;
                }
            }
            logD("Releasing done.");
        }
    }

    public void releaseEglSurface(final Runnable runnable) {
        this.eglSurfaceCreationRunnable.setSurface(null);
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler == null) {
                runnable.run();
            } else {
                handler.removeCallbacks(this.eglSurfaceCreationRunnable);
                this.renderThreadHandler.postAtFrontOfQueue(new Runnable() { // from class: org.webrtc.EglRenderer$$f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f321700d.lambda$releaseEglSurface$5(runnable);
                    }
                });
            }
        }
    }

    public void removeFrameListener(final FrameListener frameListener) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler == null) {
                return;
            }
            if (Thread.currentThread() == this.renderThreadHandler.getLooper().getThread()) {
                throw new RuntimeException("removeFrameListener must not be called on the render thread.");
            }
            postToRenderThread(new Runnable() { // from class: org.webrtc.EglRenderer$$b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321688d.lambda$removeFrameListener$4(countDownLatch, frameListener);
                }
            });
            ThreadUtils.awaitUninterruptibly(countDownLatch);
        }
    }

    public void setErrorCallback(ErrorCallback errorCallback) {
        this.errorCallback = errorCallback;
    }

    public void setFpsReduction(float f16) {
        logD("setFpsReduction: " + f16);
        synchronized (this.fpsReductionLock) {
            long j16 = this.minRenderPeriodNs;
            if (f16 <= 0.0f) {
                this.minRenderPeriodNs = Database.DictDefaultMatchValue;
            } else {
                this.minRenderPeriodNs = (long) (TimeUnit.SECONDS.toNanos(1L) / f16);
            }
            if (this.minRenderPeriodNs != j16) {
                this.nextFrameTimeNs = System.nanoTime();
            }
        }
    }

    public void setFrameWithGLCallback(OnFrameInGLEnv onFrameInGLEnv) {
        this.mFrameWithGLCallback = onFrameInGLEnv;
    }

    public void setLayoutAspectRatio(float f16) {
        logD("setLayoutAspectRatio: " + f16);
        synchronized (this.layoutLock) {
            this.layoutAspectRatio = f16;
        }
    }

    public void setMirror(boolean z16) {
        logD("setMirrorHorizontally: " + z16);
        synchronized (this.layoutLock) {
            this.mirrorHorizontally = z16;
        }
    }

    public void setMirrorVertically(boolean z16) {
        logD("setMirrorVertically: " + z16);
        synchronized (this.layoutLock) {
            this.mirrorVertically = z16;
        }
    }

    public EglRenderer(String str, VideoFrameDrawer videoFrameDrawer) {
        this.mFrameWithGLCallback = null;
        this.handlerLock = new Object();
        this.frameListeners = new ArrayList<>();
        this.fpsReductionLock = new Object();
        this.drawMatrix = new Matrix();
        this.frameLock = new Object();
        this.layoutLock = new Object();
        this.currentStats = new PerformanceStatistics();
        this.detailedPerformanceInspector = new PerformanceInspector();
        this.bitmapTextureFramebuffer = new GlTextureFrameBuffer(NativeBitmapStruct.GLFormat.GL_RGBA);
        this.logStatisticsRunnable = new Runnable() { // from class: org.webrtc.EglRenderer.1
            @Override // java.lang.Runnable
            public void run() {
                EglRenderer.this.logStatistics();
                synchronized (EglRenderer.this.handlerLock) {
                    if (EglRenderer.this.renderThreadHandler != null) {
                        EglRenderer.this.renderThreadHandler.removeCallbacks(EglRenderer.this.logStatisticsRunnable);
                        EglRenderer.this.renderThreadHandler.postDelayed(EglRenderer.this.logStatisticsRunnable, TimeUnit.SECONDS.toMillis(4L));
                    }
                }
            }
        };
        this.eglSurfaceCreationRunnable = new EglSurfaceCreation();
        this.name = str;
        this.frameDrawer = videoFrameDrawer;
    }

    public void addFrameListener(FrameListener frameListener, float f16, RendererCommon.GlDrawer glDrawer) {
        addFrameListener(frameListener, f16, glDrawer, false);
    }

    public void clearImage(final float f16, final float f17, final float f18, final float f19) {
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler == null) {
                return;
            }
            handler.postAtFrontOfQueue(new Runnable() { // from class: org.webrtc.EglRenderer$$g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321702d.lambda$clearImage$6(f16, f17, f18, f19);
                }
            });
        }
    }

    public void createEglSurface(SurfaceTexture surfaceTexture) {
        createEglSurfaceInternal(surfaceTexture);
    }

    public void addFrameListener(final FrameListener frameListener, final float f16, final RendererCommon.GlDrawer glDrawer, final boolean z16) {
        postToRenderThread(new Runnable() { // from class: org.webrtc.EglRenderer$$e
            @Override // java.lang.Runnable
            public final void run() {
                this.f321695d.lambda$addFrameListener$3(glDrawer, frameListener, f16, z16);
            }
        });
    }

    public void init(EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        init(context, iArr, glDrawer, false);
    }
}
