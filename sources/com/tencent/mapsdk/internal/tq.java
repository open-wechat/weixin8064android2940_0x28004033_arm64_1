package com.tencent.mapsdk.internal;

import android.opengl.GLUtils;
import android.os.SystemClock;
import android.util.Log;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.la;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class tq extends Thread {

    /* renamed from: e, reason: collision with root package name */
    private static float f33574e = 60.0f;

    /* renamed from: n, reason: collision with root package name */
    private static final int f33575n = 12440;

    /* renamed from: o, reason: collision with root package name */
    private static final int f33576o = 4;

    /* renamed from: q, reason: collision with root package name */
    private static int f33577q = 2000;

    /* renamed from: t, reason: collision with root package name */
    private static long f33578t = 1500;

    /* renamed from: u, reason: collision with root package name */
    private static final String f33579u = "TextureGLRenderThread";

    /* renamed from: a, reason: collision with root package name */
    public boolean f33580a;

    /* renamed from: b, reason: collision with root package name */
    private WeakReference<tr> f33581b;

    /* renamed from: f, reason: collision with root package name */
    private WeakReference<Object> f33584f;

    /* renamed from: i, reason: collision with root package name */
    private EGL10 f33587i;

    /* renamed from: m, reason: collision with root package name */
    private GL f33591m;

    /* renamed from: p, reason: collision with root package name */
    private long f33592p;

    /* renamed from: c, reason: collision with root package name */
    private AtomicBoolean f33582c = new AtomicBoolean(true);

    /* renamed from: d, reason: collision with root package name */
    private AtomicBoolean f33583d = new AtomicBoolean(false);

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f33585g = false;

    /* renamed from: h, reason: collision with root package name */
    private EGLConfig f33586h = null;

    /* renamed from: j, reason: collision with root package name */
    private EGLDisplay f33588j = EGL10.EGL_NO_DISPLAY;

    /* renamed from: k, reason: collision with root package name */
    private EGLContext f33589k = EGL10.EGL_NO_CONTEXT;

    /* renamed from: l, reason: collision with root package name */
    private EGLSurface f33590l = EGL10.EGL_NO_SURFACE;

    /* renamed from: r, reason: collision with root package name */
    private volatile long f33593r = 0;

    /* renamed from: s, reason: collision with root package name */
    private boolean f33594s = false;

    public tq(tr trVar) {
        this.f33581b = new WeakReference<>(trVar);
        setName(ua.a("TR"));
        LogUtil.a(e()).c(la.a.f31704g, ua.a("TR") + " create");
    }

    private int e() {
        WeakReference<tr> weakReference = this.f33581b;
        if (weakReference == null || weakReference.get() == null) {
            return -1;
        }
        return this.f33581b.get().f30456f;
    }

    private boolean f() {
        WeakReference<Object> weakReference;
        try {
            weakReference = this.f33584f;
        } catch (Throwable th6) {
            LogUtil.d(f33579u, "initializeGLContext failed,errorDetail:" + Log.getStackTraceString(th6));
        }
        if (weakReference != null && weakReference.get() != null) {
            Object obj = this.f33584f.get();
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f33587i = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f33588j = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                LogUtil.d(f33579u, "eglGetdisplay failed,mEglDisplay == EGL10.EGL_NO_DISPLAY,errorDetail:" + GLUtils.getEGLErrorString(this.f33587i.eglGetError()));
                return false;
            }
            if (!this.f33587i.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                LogUtil.d(f33579u, "eglInitialize failed,errorDetail:" + GLUtils.getEGLErrorString(this.f33587i.eglGetError()));
                return false;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!this.f33587i.eglChooseConfig(this.f33588j, this.f33580a ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 8, 12338, 1, 12337, 4, 12352, 4, 12344} : new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 8, 12352, 4, 12344}, eGLConfigArr, 1, new int[1])) {
                LogUtil.d(f33579u, "eglChooseConfig failed,errorDetail:" + GLUtils.getEGLErrorString(this.f33587i.eglGetError()));
                return false;
            }
            EGLConfig eGLConfig = eGLConfigArr[0];
            this.f33586h = eGLConfig;
            EGLSurface eGLSurfaceEglCreateWindowSurface = this.f33587i.eglCreateWindowSurface(this.f33588j, eGLConfig, obj, null);
            this.f33590l = eGLSurfaceEglCreateWindowSurface;
            if (eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                LogUtil.d(f33579u, "eglCreateWindowSurface failed,mEglSurface == EGL10.EGL_NO_SURFACE,errorDetail:" + GLUtils.getEGLErrorString(this.f33587i.eglGetError()));
                return false;
            }
            EGLContext eGLContextEglCreateContext = this.f33587i.eglCreateContext(this.f33588j, eGLConfigArr[0], EGL10.EGL_NO_CONTEXT, new int[]{f33575n, 2, 12344});
            this.f33589k = eGLContextEglCreateContext;
            if (eGLContextEglCreateContext == EGL10.EGL_NO_CONTEXT) {
                LogUtil.d(f33579u, "eglCreateContext failed,mEglContext == EGL10.EGL_NO_CONTEXT,errorDetail:" + GLUtils.getEGLErrorString(this.f33587i.eglGetError()));
                return false;
            }
            EGL10 egl102 = this.f33587i;
            EGLDisplay eGLDisplay = this.f33588j;
            EGLSurface eGLSurface = this.f33590l;
            if (egl102.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContextEglCreateContext)) {
                this.f33591m = this.f33589k.getGL();
                return true;
            }
            LogUtil.d(f33579u, "eglMakeCurrent failed,errorDetail:" + GLUtils.getEGLErrorString(this.f33587i.eglGetError()));
            return false;
        }
        return false;
    }

    private void g() {
        WeakReference<Object> weakReference;
        LogUtil.a(e()).c(la.a.f31704g, ua.a("TR") + " update surface begin");
        while (this.f33582c.get() && !this.f33583d.get() && SystemClock.elapsedRealtime() - this.f33592p <= f33577q) {
            h();
            try {
                weakReference = this.f33584f;
            } catch (Throwable th6) {
                LogUtil.d(f33579u, "updateSurface failed,errorDetail:" + Log.getStackTraceString(th6));
                LogUtil.a(e()).e(la.a.f31704g, ua.a("TR") + " update surface failed", th6);
            }
            if (weakReference != null && weakReference.get() != null) {
                EGLSurface eGLSurfaceEglCreateWindowSurface = this.f33587i.eglCreateWindowSurface(this.f33588j, this.f33586h, this.f33584f.get(), null);
                this.f33590l = eGLSurfaceEglCreateWindowSurface;
                if (eGLSurfaceEglCreateWindowSurface != EGL10.EGL_NO_SURFACE) {
                    if (this.f33587i.eglMakeCurrent(this.f33588j, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.f33589k)) {
                        break;
                    }
                    LogUtil.d(f33579u, "eglMakeCurrent failed,errorDetail:" + GLUtils.getEGLErrorString(this.f33587i.eglGetError()));
                } else {
                    LogUtil.d(f33579u, "eglCreateWindowSurface failed,errorDetail:" + GLUtils.getEGLErrorString(this.f33587i.eglGetError()));
                }
            }
            return;
        }
        LogUtil.a(e()).c(la.a.f31704g, ua.a("TR") + " update surface end");
    }

    private void h() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.f33590l;
        if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            LogUtil.d(kx.f31650m, "the EglSurface is null or status is EGL_NO_SURFACE");
            return;
        }
        this.f33587i.eglMakeCurrent(this.f33588j, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        this.f33587i.eglDestroySurface(this.f33588j, this.f33590l);
        this.f33590l = EGL10.EGL_NO_SURFACE;
    }

    private void i() {
        EGLContext eGLContext = this.f33589k;
        if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
            LogUtil.d(kx.f31650m, "the EglContext is null or status is EGL_NO_CONTEXT");
        } else {
            this.f33587i.eglDestroyContext(this.f33588j, eGLContext);
            this.f33589k = EGL10.EGL_NO_CONTEXT;
        }
    }

    private void j() {
        EGLDisplay eGLDisplay = this.f33588j;
        if (eGLDisplay == null || eGLDisplay == EGL10.EGL_NO_DISPLAY) {
            LogUtil.d(kx.f31650m, "the EglDisplay is null or status is EGL_NO_DISPLAY");
        } else {
            this.f33587i.eglTerminate(eGLDisplay);
            this.f33588j = EGL10.EGL_NO_DISPLAY;
        }
    }

    private void k() {
        h();
        EGLContext eGLContext = this.f33589k;
        if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
            LogUtil.d(kx.f31650m, "the EglContext is null or status is EGL_NO_CONTEXT");
        } else {
            this.f33587i.eglDestroyContext(this.f33588j, eGLContext);
            this.f33589k = EGL10.EGL_NO_CONTEXT;
        }
        EGLDisplay eGLDisplay = this.f33588j;
        if (eGLDisplay == null || eGLDisplay == EGL10.EGL_NO_DISPLAY) {
            LogUtil.d(kx.f31650m, "the EglDisplay is null or status is EGL_NO_DISPLAY");
        } else {
            this.f33587i.eglTerminate(eGLDisplay);
            this.f33588j = EGL10.EGL_NO_DISPLAY;
        }
    }

    public final void a() {
        LogUtil.a(e()).c(la.a.f31704g, ua.a("TR") + " pause");
        this.f33583d.set(true);
        synchronized (this) {
            notifyAll();
        }
    }

    public final void b() {
        LogUtil.a(e()).c(la.a.f31704g, ua.a("TR") + " resume");
        this.f33583d.set(false);
        synchronized (this) {
            notifyAll();
        }
    }

    public final void c() {
        LogUtil.a(e()).c(la.a.f31704g, ua.a("TR") + " destroy");
        this.f33582c.set(false);
        this.f33583d.set(false);
        synchronized (this) {
            notifyAll();
        }
    }

    public final void d() {
        this.f33594s = true;
        this.f33593r = SystemClock.elapsedRealtime();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException {
        WeakReference<Object> weakReference;
        super.run();
        LogUtil.a(e()).c(la.a.f31704g, ua.a("TR") + " start");
        WeakReference<tr> weakReference2 = this.f33581b;
        if (weakReference2 != null && weakReference2.get() != null) {
            this.f33581b.get().F();
        }
        boolean zF = false;
        while (this.f33582c.get()) {
            while (this.f33582c.get() && ((weakReference = this.f33584f) == null || weakReference.get() == null)) {
                synchronized (this) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            if (!zF) {
                zF = f();
            }
            if (zF) {
                try {
                    synchronized (this) {
                        while (this.f33582c.get() && this.f33583d.get()) {
                            wait();
                        }
                    }
                    if (this.f33585g) {
                        this.f33592p = SystemClock.elapsedRealtime();
                        g();
                        this.f33594s = true;
                        this.f33585g = false;
                        d();
                    }
                    WeakReference<tr> weakReference3 = this.f33581b;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        tr trVar = this.f33581b.get();
                        if (!this.f33594s || SystemClock.elapsedRealtime() - this.f33593r >= f33578t) {
                            this.f33594s = false;
                            this.f33593r = 0L;
                        } else if (trVar != null) {
                            trVar.J();
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (trVar != null && trVar.a((GL10) this.f33591m)) {
                            this.f33587i.eglSwapBuffers(this.f33588j, this.f33590l);
                        }
                        int iElapsedRealtime = (int) ((1000.0f / f33574e) - (SystemClock.elapsedRealtime() - jElapsedRealtime));
                        if (iElapsedRealtime > 0) {
                            synchronized (this) {
                                try {
                                    wait(iElapsedRealtime);
                                } catch (InterruptedException unused2) {
                                }
                            }
                        }
                    }
                } catch (Throwable th6) {
                    if (this.f33582c.get() || !(th6 instanceof InterruptedException)) {
                        LogUtil.d(f33579u, "TextureGLRenderThread Render Exception:" + Log.getStackTraceString(th6));
                        LogUtil.a(e()).d(la.a.f31704g, ua.a("TR") + " interrupted", th6);
                    }
                }
            }
        }
        LogUtil.a(e()).c(la.a.f31704g, ua.a("TR") + " destroy GL");
        WeakReference<tr> weakReference4 = this.f33581b;
        if (weakReference4 != null && weakReference4.get() != null) {
            this.f33581b.get().G();
            this.f33581b = null;
        }
        h();
        EGLContext eGLContext = this.f33589k;
        if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
            LogUtil.d(kx.f31650m, "the EglContext is null or status is EGL_NO_CONTEXT");
        } else {
            this.f33587i.eglDestroyContext(this.f33588j, eGLContext);
            this.f33589k = EGL10.EGL_NO_CONTEXT;
        }
        EGLDisplay eGLDisplay = this.f33588j;
        if (eGLDisplay == null || eGLDisplay == EGL10.EGL_NO_DISPLAY) {
            LogUtil.d(kx.f31650m, "the EglDisplay is null or status is EGL_NO_DISPLAY");
        } else {
            this.f33587i.eglTerminate(eGLDisplay);
            this.f33588j = EGL10.EGL_NO_DISPLAY;
        }
    }

    public final void a(Object obj) {
        WeakReference<Object> weakReference = this.f33584f;
        if (weakReference != null && weakReference.get() != null) {
            this.f33585g = true;
        }
        this.f33584f = new WeakReference<>(obj);
        synchronized (this) {
            notifyAll();
        }
    }

    public static void a(float f16) {
        if (f16 <= 0.0f) {
            LogUtil.e(kx.f31650m, "\u5e27\u7387\u8bbe\u7f6e\u4e0d\u5728\u6709\u6548\u503c\u8303\u56f4\u5185");
        } else {
            f33574e = f16;
        }
    }

    private void a(boolean z16) {
        this.f33580a = z16;
    }
}
