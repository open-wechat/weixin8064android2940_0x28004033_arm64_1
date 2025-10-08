package kv3;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes13.dex */
public abstract class a0 implements Runnable {

    /* renamed from: d */
    public final SurfaceTexture f294274d;

    /* renamed from: e */
    public EGL10 f294275e;

    /* renamed from: f */
    public EGLDisplay f294276f;

    /* renamed from: g */
    public EGLContext f294277g;

    /* renamed from: h */
    public EGLSurface f294278h;

    /* renamed from: i */
    public int f294279i;

    /* renamed from: m */
    public int f294280m;

    /* renamed from: q */
    public z f294284q;

    /* renamed from: o */
    public volatile boolean f294282o = false;

    /* renamed from: p */
    public final Object f294283p = new Object();

    /* renamed from: n */
    public volatile boolean f294281n = true;

    public a0(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.f294274d = surfaceTexture;
        this.f294279i = i16;
        this.f294280m = i17;
    }

    public abstract boolean a();

    public abstract void b();

    public final void c() {
        EGLConfig eGLConfig;
        SnsMethodCalculate.markStartTimeMs("initGLContext", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f294275e = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f294276f = eGLDisplayEglGetDisplay;
        this.f294275e.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        SnsMethodCalculate.markStartTimeMs("chooseEglConfig", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        SnsMethodCalculate.markStartTimeMs("getOpenGLConfig", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        SnsMethodCalculate.markEndTimeMs("getOpenGLConfig", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        if (!this.f294275e.eglChooseConfig(this.f294276f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Failed to choose config: " + GLUtils.getEGLErrorString(this.f294275e.eglGetError()));
            SnsMethodCalculate.markEndTimeMs("chooseEglConfig", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            throw illegalArgumentException;
        }
        if (iArr[0] > 0) {
            eGLConfig = eGLConfigArr[0];
            SnsMethodCalculate.markEndTimeMs("chooseEglConfig", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        } else {
            SnsMethodCalculate.markEndTimeMs("chooseEglConfig", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            eGLConfig = null;
        }
        EGL10 egl102 = this.f294275e;
        EGLDisplay eGLDisplay = this.f294276f;
        SnsMethodCalculate.markStartTimeMs("createContext", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        EGLContext eGLContextEglCreateContext = egl102.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
        SnsMethodCalculate.markEndTimeMs("createContext", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        this.f294277g = eGLContextEglCreateContext;
        EGLSurface eGLSurfaceEglCreateWindowSurface = this.f294275e.eglCreateWindowSurface(this.f294276f, eGLConfig, this.f294274d, null);
        this.f294278h = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
            RuntimeException runtimeException = new RuntimeException("GL Error: " + GLUtils.getEGLErrorString(this.f294275e.eglGetError()));
            SnsMethodCalculate.markEndTimeMs("initGLContext", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            throw runtimeException;
        }
        if (this.f294275e.eglMakeCurrent(this.f294276f, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.f294277g)) {
            SnsMethodCalculate.markEndTimeMs("initGLContext", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            return;
        }
        RuntimeException runtimeException2 = new RuntimeException("GL Make current error: " + GLUtils.getEGLErrorString(this.f294275e.eglGetError()));
        SnsMethodCalculate.markEndTimeMs("initGLContext", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        throw runtimeException2;
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        this.f294281n = false;
        this.f294282o = false;
        synchronized (this.f294283p) {
            try {
                this.f294283p.notifyAll();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        this.f294282o = false;
        synchronized (this.f294283p) {
            try {
                this.f294283p.notifyAll();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        SnsMethodCalculate.markStartTimeMs("tryInitOpenGL", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        try {
            c();
            if (this.f294284q != null) {
                SnsMethodCalculate.markStartTimeMs("onOpenGLInit", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                w.e("AdAlphaPlayerView", "onOpenGLInit");
                SnsMethodCalculate.markEndTimeMs("onOpenGLInit", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            }
            SnsMethodCalculate.markEndTimeMs("tryInitOpenGL", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            z16 = false;
        } catch (Throwable th6) {
            w.c("TextureSurfaceRenderer", "initGL failed", th6);
            if (this.f294284q != null) {
                AdAlphaPlayerView adAlphaPlayerView = (AdAlphaPlayerView) this.f294284q;
                adAlphaPlayerView.getClass();
                SnsMethodCalculate.markStartTimeMs("onOpenGLInitFailed", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                w.b("AdAlphaPlayerView", "onOpenGLInitFailed");
                x.a().b(new s(adAlphaPlayerView));
                SnsMethodCalculate.markEndTimeMs("onOpenGLInitFailed", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            }
            SnsMethodCalculate.markEndTimeMs("tryInitOpenGL", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            z16 = true;
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("tryInitOpenGLComponent", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        try {
            b();
            z zVar = this.f294284q;
            if (zVar != null) {
                ((AdAlphaPlayerView) zVar).c();
            }
            SnsMethodCalculate.markEndTimeMs("tryInitOpenGLComponent", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            z17 = false;
        } catch (Throwable th7) {
            w.c("TextureSurfaceRenderer", "initGLComponents failed", th7);
            if (this.f294284q != null) {
                AdAlphaPlayerView adAlphaPlayerView2 = (AdAlphaPlayerView) this.f294284q;
                adAlphaPlayerView2.getClass();
                SnsMethodCalculate.markStartTimeMs("onOpenGLComponentsInitFailed", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                w.b("AdAlphaPlayerView", "onOpenGLComponentsInitFailed");
                x.a().b(new d(adAlphaPlayerView2));
                SnsMethodCalculate.markEndTimeMs("onOpenGLComponentsInitFailed", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            }
            SnsMethodCalculate.markEndTimeMs("tryInitOpenGLComponent", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            z17 = true;
        }
        if (z17) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            return;
        }
        w.a("TextureSurfaceRenderer", "OpenGL init OK.");
        SnsMethodCalculate.markStartTimeMs("loopDraw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        synchronized (this.f294283p) {
            while (this.f294281n) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (a()) {
                        this.f294275e.eglSwapBuffers(this.f294276f, this.f294278h);
                    }
                    long jCurrentTimeMillis2 = 32 - (System.currentTimeMillis() - jCurrentTimeMillis);
                    if (jCurrentTimeMillis2 > 0) {
                        try {
                            if (this.f294282o) {
                                this.f294283p.wait(300L);
                            } else {
                                this.f294283p.wait(jCurrentTimeMillis2);
                            }
                        } catch (InterruptedException e16) {
                            w.d("TextureSurfaceRenderer", e16);
                        }
                    }
                } catch (Throwable th8) {
                    SnsMethodCalculate.markEndTimeMs("loopDraw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
                    throw th8;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("loopDraw", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        v vVar = (v) this;
        SnsMethodCalculate.markStartTimeMs("releaseGLComponents", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        GLES20.glDeleteTextures(1, vVar.f294307t, 0);
        GLES20.glDeleteProgram(vVar.f294308u);
        vVar.f294311x.release();
        vVar.f294311x.setOnFrameAvailableListener(null);
        w.a("AlphaTextureRenderer", "releaseGLComponents");
        SnsMethodCalculate.markEndTimeMs("releaseGLComponents", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AlphaTextureRenderer");
        z zVar2 = this.f294284q;
        if (zVar2 != null) {
            ((AdAlphaPlayerView) zVar2).getClass();
            SnsMethodCalculate.markStartTimeMs("onOpenGLComponentsRelease", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            w.e("AdAlphaPlayerView", "onOpenGLComponentsRelease");
            SnsMethodCalculate.markEndTimeMs("onOpenGLComponentsRelease", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        }
        SnsMethodCalculate.markStartTimeMs("releaseGLContext", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        EGL10 egl10 = this.f294275e;
        EGLDisplay eGLDisplay = this.f294276f;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        this.f294275e.eglDestroySurface(this.f294276f, this.f294278h);
        this.f294275e.eglDestroyContext(this.f294276f, this.f294277g);
        this.f294275e.eglTerminate(this.f294276f);
        w.a("TextureSurfaceRenderer", "OpenGL deinit OK.");
        SnsMethodCalculate.markEndTimeMs("releaseGLContext", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
        z zVar3 = this.f294284q;
        if (zVar3 != null) {
            ((AdAlphaPlayerView) zVar3).getClass();
            SnsMethodCalculate.markStartTimeMs("onOpenGLRelease", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            w.e("AdAlphaPlayerView", "onOpenGLRelease");
            SnsMethodCalculate.markEndTimeMs("onOpenGLRelease", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        }
        w.a("TextureSurfaceRenderer", "OpenGL loop end.");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
    }
}
