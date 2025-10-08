package com.tencent.magicbrush;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.eclipsesource.mmv8.Platform;
import com.github.henryye.nativeiv.BaseImageDecodeService;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.github.henryye.nativeiv.api.IImageDecodeService;
import com.tencent.magicbrush.ext_texture.MBExternalTexturePlugin;
import com.tencent.magicbrush.handler.JsTouchEventHandler;
import com.tencent.magicbrush.handler.fs.IMBFileSystemInner;
import com.tencent.magicbrush.internal.EventDispatcher;
import com.tencent.magicbrush.ui.MBViewManager;
import com.tencent.magicbrush.ui.MagicBrushView;
import fg.c$$a;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import og.i$$a;

/* loaded from: classes8.dex */
public abstract class MBRuntime {

    /* renamed from: i */
    public static final /* synthetic */ int f30016i = 0;

    /* renamed from: a */
    public volatile long f30017a;

    /* renamed from: b */
    public MBParams f30018b;

    /* renamed from: f */
    public volatile jg.g f30022f;

    /* renamed from: g */
    public ng.c f30023g;

    /* renamed from: c */
    public fg.w f30019c = null;

    /* renamed from: d */
    public BaseImageDecodeService f30020d = null;

    /* renamed from: e */
    public MBExternalTexturePlugin f30021e = null;

    /* renamed from: h */
    public final fg.h f30024h = new fg.h(this);

    public static class MBParams {
        public String program_binary_path;
        public String render_thread_name;
        public String sdcard_path;
        public boolean allow_antialias_ = false;
        public float device_pixel_ratio_ = -1.0f;
        public int screen_width_ = -1;
        public int screen_height_ = -1;
        public boolean enable_gfx = true;
        public float gc_factor = 0.0f;
        public boolean enable_window_attributes_alpha = false;
        public boolean render_thread_profiler = false;
        public ng.b animationFrameHandlerStrategy = ng.b.ChoreographerInJsThread;
        public IMBFileSystemInner file_system_ = null;
        public hg.j resDelegate = null;
        public boolean sync_surface_destroy = true;
        public boolean enable_gpu_unwrap = false;
        public long app_brand_runtime = 0;
        public boolean enable_angle_translator = false;
        public float max_available_fps = 60.0f;
        public boolean enable_program_binary = false;
        public boolean suspend_raf_when_no_window = true;
        public boolean fetch_fps_by_period = true;
        public int enable_parallel_shader_compile = 0;
        public boolean enable_window_refactor = false;
        public boolean enable_cmdbuffer_canvas2d = false;
        public boolean enable_unified_cmdbuffer = false;
    }

    static {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "enter static block", new Object[0]);
        hg.d.a();
    }

    private native int[] nativeGetCanvasSize(long j16, int i16);

    private native int nativeGetGLThreadTid(long j16);

    private native int nativeGetJsThreadTid(long j16);

    private native void nativeMarkNeedCallbackBeforeSwapThisFrame(long j16);

    public native void nativeNotifyLoadDataFromURL(long j16, String str, byte[] bArr);

    private native void nativeNotifyScreenSizeChanged(long j16, int i16, int i17);

    private native void nativeSetupFrameCapture(long j16, int i16);

    private native void nativeStartCaptureFrames(long j16, int i16, int i17);

    private native void nativeStopCaptureFrames(long j16, int i16);

    public void applyWindowAttributes(int i16, boolean z16) {
        og.i.b(new fg.n(this, i16, z16));
    }

    /* renamed from: b */
    public abstract fg.b getF30030n();

    public void beforeSwap(boolean z16) {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "hy: beforeSwap! %b", Boolean.valueOf(z16));
        fg.w wVar = this.f30019c;
        if (wVar != null) {
            c$$a c__a = (c$$a) wVar;
            fg.b this$0 = c__a.f228784a;
            kotlin.jvm.internal.o.g(this$0, "this$0");
            fg.c this$1 = c__a.f228788e;
            kotlin.jvm.internal.o.g(this$1, "this$1");
            hg.i.b("MagicBrush.MBCanvasHandler", "hy: is swap all window: " + z16, new Object[0]);
            this$1.b(this$0.c(c__a.f228785b, c__a.f228786c, c__a.f228787d));
        }
    }

    public final int c(float f16, float f17, float f18, float f19, int i16, int i17) {
        fg.b0 f30031o = getF30031o();
        Objects.requireNonNull(f30031o);
        MagicBrushView magicBrushViewQ = f30031o.q();
        float f26 = this.f30018b.device_pixel_ratio_;
        if (f26 <= 0.0f) {
            throw new IllegalStateException("device pixel ratio is null");
        }
        float f27 = f16 * f26;
        float f28 = f17 * f26;
        float f29 = f18 * f26;
        float f36 = f19 * f26;
        magicBrushViewQ.setCanvasId(i17);
        fg.b0 f30031o2 = getF30031o();
        Objects.requireNonNull(f30031o2);
        f30031o2.r(magicBrushViewQ, Math.round(f27), Math.round(f28), Math.round(f29), Math.round(f36), i16);
        return magicBrushViewQ.getVirtualElementId();
    }

    public Bitmap captureScreen(int i16, int i17, int i18, Bitmap bitmap) {
        fg.b f30030n = getF30030n();
        f30030n.getClass();
        if (!(i17 > 0 && i18 > 0)) {
            String str = String.format("captureScreenCanvas of [%d] [%d, %d]", Arrays.copyOf(new Object[]{Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            throw new IllegalStateException(str.toString());
        }
        MagicBrushView magicBrushViewF = f30030n.f(i16);
        if (magicBrushViewF == null) {
            return null;
        }
        Handler handler = og.i.f319445a;
        og.h hVar = new og.h(new i$$a(new fg.d(magicBrushViewF, i17, i18, bitmap)));
        og.i.b(hVar);
        return (Bitmap) hVar.b();
    }

    public synchronized boolean d() {
        return this.f30017a == 0;
    }

    public boolean doInnerLoopTask() {
        if (this.f30022f != null) {
            return this.f30022f.d();
        }
        return true;
    }

    public void e() {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.pause ", new Object[0]);
        fg.h hVar = this.f30024h;
        Handler handler = hVar.f228817d;
        if (handler != null) {
            handler.removeCallbacks(hVar.f228818e);
            hVar.f228817d = null;
        }
        o(new fg.p(this));
    }

    public void f() {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.resume ", new Object[0]);
        if (this.f30018b.fetch_fps_by_period) {
            fg.h hVar = this.f30024h;
            if (hVar.f228817d == null) {
                Handler handler = new Handler(Looper.getMainLooper());
                hVar.f228817d = handler;
                handler.post(hVar.f228818e);
            }
        }
        o(new fg.o(this));
    }

    public void g(int i16, int i17, long j16, jg.b bVar) {
        if (this.f30017a == 0) {
            JsTouchEventHandler jsTouchEventHandler = (JsTouchEventHandler) ((jg.d) bVar).f279776a.get();
            if (jsTouchEventHandler != null) {
                jsTouchEventHandler.nativeFreeTouchEvent(j16);
                return;
            }
            return;
        }
        jg.g gVar = this.f30022f;
        if (gVar != null) {
            gVar.j(new fg.l(this, bVar, j16, i17, i16), false);
            return;
        }
        JsTouchEventHandler jsTouchEventHandler2 = (JsTouchEventHandler) ((jg.d) bVar).f279776a.get();
        if (jsTouchEventHandler2 != null) {
            jsTouchEventHandler2.nativeFreeTouchEvent(j16);
        }
    }

    public void h(int i16, int i17, SurfaceTexture surfaceTexture, int i18, int i19, boolean z16) {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.notifyWindowAvailable windowId:%d canvasId:%d %s", Integer.valueOf(i17), Integer.valueOf(i16), surfaceTexture);
        if (this.f30018b.enable_window_refactor) {
            i(i16, i17, new Surface(surfaceTexture), i18, i19, z16);
        } else {
            if (i17 < 0) {
                throw new IllegalArgumentException("windowId < 0");
            }
            o(new fg.s(this, surfaceTexture, i17, i18, i19, z16));
        }
    }

    public void i(int i16, int i17, Surface surface, int i18, int i19, boolean z16) {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "hy: notifyWindowAvailable: %d, %d, %d, %d %s", Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(i19), surface);
        if (this.f30018b.enable_window_refactor) {
            synchronized (this) {
                nativeNotifyWindowAvailableForSurface(this.f30017a, i17, i16, surface, i18, i19, z16);
            }
        } else {
            if (surface == null) {
                throw new RuntimeException("surface == null");
            }
            o(new fg.t(this, i17, i16, surface, i18, i19, z16));
        }
    }

    public int insertElement(float f16, float f17, float f18, float f19, int i16, int i17) {
        int iC;
        try {
            iC = c(f16, f17, f18, f19, i16, i17);
            try {
                hg.i.b("MicroMsg.MagicBrush.MBRuntime", "dl: ScreenCanvas: insertElement a ScreenCanvas [%f, %f, %f, %f, %d]...done", Float.valueOf(f16), Float.valueOf(f17), Float.valueOf(f18), Float.valueOf(f19), Integer.valueOf(i16));
            } catch (Exception e16) {
                e = e16;
                hg.i.c("MicroMsg.MagicBrush.MBRuntime", e, "dl: ScreenCanvas: insertElement failed", new Object[0]);
                hg.i.b("MicroMsg.MagicBrush.MBRuntime", "dl: ScreenCanvas: insertElement a ScreenCanvas, result = [%d]", Integer.valueOf(iC));
                return iC;
            }
        } catch (Exception e17) {
            e = e17;
            iC = -1;
        }
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "dl: ScreenCanvas: insertElement a ScreenCanvas, result = [%d]", Integer.valueOf(iC));
        return iC;
    }

    public void j(int i16, Surface surface, int i17, int i18) {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.notifyWindowChanged Surface[%s] %d, %d", surface, Integer.valueOf(i17), Integer.valueOf(i18));
        if (this.f30018b.enable_window_refactor) {
            synchronized (this) {
                nativeNotifyWindowChangedForSurface(this.f30017a, i16, surface, i17, i18);
            }
        } else {
            if (i16 < 0) {
                throw new IllegalArgumentException("windowId < 0");
            }
            o(new fg.v(this, surface, i16, i17, i18));
        }
    }

    public void k(int i16, SurfaceTexture surfaceTexture, boolean z16) throws ExecutionException, InterruptedException, TimeoutException {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.notifyWindowDestroyed shouldDestroySync: %b", Boolean.valueOf(z16));
        if (this.f30017a == 0) {
            return;
        }
        MBParams mBParams = this.f30018b;
        if (mBParams.enable_window_refactor) {
            synchronized (this) {
                nativeNotifyWindowDestroyed(this.f30017a, i16);
            }
            return;
        }
        if (i16 < 0) {
            throw new IllegalArgumentException("windowId < 0");
        }
        Runnable jVar = new fg.j(this, i16, surfaceTexture);
        if (!z16) {
            hg.i.b("MicroMsg.MagicBrush.MBRuntime", "[surface] destroy window(surfacetexture) runOnJsThreadIgnorePause windowId:%d %s", Integer.valueOf(i16), surfaceTexture);
            o(jVar);
            return;
        }
        boolean z17 = mBParams.sync_surface_destroy;
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "[surface] destroy window(surfacetexture) param:true windowId:%d sync?%b %s", Integer.valueOf(i16), Boolean.valueOf(z17), surfaceTexture);
        if (z17) {
            og.h hVar = new og.h(jVar);
            if (o(hVar)) {
                hVar.a(3000L);
                hVar.f319444d.isDone();
            }
        } else {
            o(jVar);
        }
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "[surface] destroy window(surfacetexture) done. windowId:%d", Integer.valueOf(i16));
    }

    public void l(int i16, Surface surface, boolean z16) throws ExecutionException, InterruptedException, TimeoutException {
        boolean zIsDone;
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "hy: notifyWindowDestroyed: %d", Integer.valueOf(i16));
        if (this.f30017a == 0) {
            return;
        }
        if (this.f30018b.enable_window_refactor) {
            synchronized (this) {
                nativeNotifyWindowDestroyed(this.f30017a, i16);
            }
            return;
        }
        if (i16 < 0) {
            throw new IllegalArgumentException("windowId < 0");
        }
        synchronized (this) {
            if (this.f30017a != 0) {
                nativeNotifyBeforeWindowDestroyed(this.f30017a, i16);
            }
        }
        boolean z17 = this.f30018b.sync_surface_destroy || z16;
        Runnable kVar = new fg.k(this, i16);
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "[surface] destroy window(surface) windowId:%d sync?%b", Integer.valueOf(i16), Boolean.valueOf(z17));
        if (!z17) {
            o(kVar);
            return;
        }
        jg.g gVar = this.f30022f;
        og.h hVar = new og.h(kVar);
        if (o(hVar)) {
            hVar.a(3000L);
            zIsDone = hVar.f319444d.isDone();
        } else {
            zIsDone = false;
        }
        if (zIsDone) {
            return;
        }
        Object[] objArr = new Object[1];
        objArr[0] = gVar != null ? gVar.e() : Platform.UNKNOWN;
        hg.i.a("MicroMsg.MagicBrush.MBRuntime", "notifyWindowDestroyed, but await fail. [deadlock]:    %s", objArr);
    }

    public void m(fg.w wVar) {
        this.f30019c = wVar;
        nativeMarkNeedCallbackBeforeSwapThisFrame(this.f30017a);
    }

    public boolean n(Runnable runnable) {
        jg.g gVar;
        if (runnable == null || this.f30017a == 0 || (gVar = this.f30022f) == null) {
            return false;
        }
        gVar.j(new fg.q(this, runnable), false);
        return true;
    }

    public native void nativeBindTo(long j16, long j17, long j18, long j19);

    public native Bitmap nativeCaptureCanvas(long j16, int i16);

    public native Bitmap nativeCaptureScreen(long j16, int i16);

    public native long nativeCreate(MBParams mBParams, IImageDecodeService iImageDecodeService, EventDispatcher eventDispatcher);

    public native void nativeDestroy(long j16);

    public native float[] nativeGetCurrentFps(long j16);

    public native float nativeGetCurrentFpsVariance(long j16);

    public native int nativeGetDrawCalls(long j16);

    public native int nativeGetFrameCounter(long j16);

    public native boolean nativeGetIsMali(long j16);

    public native int nativeGetTriangles(long j16);

    public native int nativeGetVertexes(long j16);

    public native void nativeInit(long j16, MBExternalTexturePlugin mBExternalTexturePlugin);

    public native void nativeLazyLoadBox2D(long j16, String str);

    public native void nativeLazyLoadPhysx(long j16, String str);

    public native void nativeNotifyAnimationFrame(long j16, double d16);

    public native void nativeNotifyAnimationFrameLooper(long j16);

    public native void nativeNotifyBeforeWindowDestroyed(long j16, int i16);

    public native void nativeNotifyImageDecoded(long j16, String str, Object obj, ImageDecodeConfig imageDecodeConfig);

    public native void nativeNotifyTouchEvent(long j16, int i16, int i17, long j17);

    public native void nativeNotifyWindowAvailable(long j16, int i16, SurfaceTexture surfaceTexture, int i17, int i18, boolean z16);

    public native void nativeNotifyWindowAvailableForSurface(long j16, int i16, int i17, Surface surface, int i18, int i19, boolean z16);

    public native void nativeNotifyWindowChanged(long j16, int i16, SurfaceTexture surfaceTexture, int i17, int i18);

    public native void nativeNotifyWindowChangedForSurface(long j16, int i16, Surface surface, int i17, int i18);

    public native void nativeNotifyWindowDestroyed(long j16, int i16);

    public native void nativePause(long j16);

    public native void nativeRegisterExtSurface(long j16, int i16, String str, int i17, int i18, Surface surface, boolean z16);

    public native void nativeResume(long j16);

    public native void nativeSetEnableInspectFpsVariance(long j16, boolean z16);

    public native void nativeSetUserPreferredFps(long j16, double d16);

    public native void nativeStopAnimationFrameLooper(long j16);

    public native void nativeUnregisterExtSurface(long j16, int i16, String str);

    public boolean o(Runnable runnable) {
        jg.g gVar;
        if (runnable == null || this.f30017a == 0 || (gVar = this.f30022f) == null) {
            return false;
        }
        gVar.j(new fg.r(this, runnable), true);
        return true;
    }

    public void onFrameCaptureGenerated(String str) {
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "frame capture file generated %s", str);
        hg.j jVar = this.f30018b.resDelegate;
        if (jVar != null) {
            jVar.a(str);
        }
    }

    /* renamed from: p */
    public abstract fg.b0 getF30031o();

    /* renamed from: q */
    public abstract MBViewManager getF30029m();

    public void removeElement(int i16) {
        try {
            MagicBrushView magicBrushViewFindOrNull = getF30029m().findOrNull(i16);
            if (magicBrushViewFindOrNull == null) {
                hg.i.a("MicroMsg.MagicBrush.MBRuntime", "dl: ScreenCanvas: removeElement window_id = [%d] not found!", Integer.valueOf(i16));
                return;
            }
            fg.b0 f30031o = getF30031o();
            Objects.requireNonNull(f30031o);
            f30031o.A(magicBrushViewFindOrNull);
            hg.i.b("MicroMsg.MagicBrush.MBRuntime", "dl: ScreenCanvas: removeElement a ScreenCanvas window_id = [%d]...done", Integer.valueOf(i16));
        } catch (Exception e16) {
            hg.i.c("MicroMsg.MagicBrush.MBRuntime", e16, "dl: ScreenCanvas: removeElement failed", new Object[0]);
        }
    }

    public void resumeLoopTasks() {
        if (this.f30022f != null) {
            this.f30022f.a();
        }
    }

    public void setTouchableRectList(int i16, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        try {
            MagicBrushView magicBrushViewFindOrNull = getF30029m().findOrNull(i16);
            if (magicBrushViewFindOrNull == null) {
                hg.i.a("MicroMsg.MagicBrush.MBRuntime", "ScreenCanvas: setTouchableRectList window_id = [%d] not found!", Integer.valueOf(i16));
                return;
            }
            float f16 = this.f30018b.device_pixel_ratio_;
            for (int i17 = 0; i17 < fArr.length; i17++) {
                fArr[i17] = fArr[i17] * f16;
                fArr2[i17] = fArr2[i17] * f16;
                fArr3[i17] = fArr3[i17] * f16;
                fArr4[i17] = fArr4[i17] * f16;
            }
            fg.b0 f30031o = getF30031o();
            Objects.requireNonNull(f30031o);
            f30031o.m(magicBrushViewFindOrNull, fArr, fArr2, fArr3, fArr4);
            hg.i.b("MicroMsg.MagicBrush.MBRuntime", "ScreenCanvas: setTouchableRectList for window_id = [%d]...done", Integer.valueOf(i16));
        } catch (Exception e16) {
            hg.i.c("MicroMsg.MagicBrush.MBRuntime", e16, "ScreenCanvas: setTouchableRect failed", new Object[0]);
        }
    }

    public void updateElement(int i16, float f16, float f17, float f18, float f19, int i17) {
        try {
            MagicBrushView magicBrushViewFindOrNull = getF30029m().findOrNull(i16);
            if (magicBrushViewFindOrNull == null) {
                hg.i.a("MicroMsg.MagicBrush.MBRuntime", "dl: ScreenCanvas: updateElement window_id = [%d] not found!", Integer.valueOf(i16));
                return;
            }
            try {
                float f26 = this.f30018b.device_pixel_ratio_;
                if (f26 <= 0.0f) {
                    throw new IllegalStateException("device pixel ratio is null");
                }
                fg.b0 f30031o = getF30031o();
                Objects.requireNonNull(f30031o);
                f30031o.y(magicBrushViewFindOrNull, Math.round(f16 * f26), Math.round(f17 * f26), Math.round(f18 * f26), Math.round(f26 * f19), i17);
            } catch (Exception e16) {
                e = e16;
                hg.i.c("MicroMsg.MagicBrush.MBRuntime", e, "dl: ScreenCanvas: updateElement failed", new Object[0]);
            }
        } catch (Exception e17) {
            e = e17;
        }
    }
}
