package com.tencent.liteav.videobase.egl;

import android.opengl.GLES20;
import android.view.Surface;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.webrtc.EglBase;

/* loaded from: classes13.dex */
public final class a implements e<EGLContext> {

    /* renamed from: i */
    private static final int[] f28266i = {12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, 12344};

    /* renamed from: j */
    private static final int[] f28267j = {12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};

    /* renamed from: b */
    private final int f28269b;

    /* renamed from: c */
    private final int f28270c;

    /* renamed from: g */
    private EGL10 f28274g;

    /* renamed from: h */
    private EGLConfig f28275h;

    /* renamed from: d */
    private EGLDisplay f28271d = EGL10.EGL_NO_DISPLAY;

    /* renamed from: e */
    private EGLContext f28272e = EGL10.EGL_NO_CONTEXT;

    /* renamed from: f */
    private EGLSurface f28273f = EGL10.EGL_NO_SURFACE;

    /* renamed from: a */
    private final String f28268a = "EGL10Helper@" + hashCode();

    private a(int i16, int i17) {
        this.f28269b = i16;
        this.f28270c = i17;
    }

    public static a a(EGLContext eGLContext, Surface surface, int i16, int i17) throws d {
        int i18;
        a aVar = new a(i16, i17);
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            aVar.f28274g = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            aVar.f28271d = eGLDisplayEglGetDisplay;
            aVar.f28274g.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            aVar.f28274g.eglChooseConfig(aVar.f28271d, surface == null ? f28266i : f28267j, eGLConfigArr, 1, new int[1]);
            aVar.f28275h = eGLConfigArr[0];
            if (LiteavSystemInfo.getSystemOSVersionInt() >= 18) {
                try {
                    aVar.f28272e = aVar.a(aVar.f28271d, aVar.f28275h, 2, eGLContext);
                } catch (d unused) {
                    LiteavLog.i(aVar.f28268a, "failed to create EGLContext of OpenGL ES 2.0, try 3.0");
                    aVar.f28272e = aVar.a(aVar.f28271d, aVar.f28275h, 3, eGLContext);
                    i18 = 3;
                }
            } else {
                aVar.f28272e = aVar.a(aVar.f28271d, aVar.f28275h, 2, eGLContext);
            }
            i18 = 2;
            LiteavLog.i(aVar.f28268a, "create eglContext " + aVar.f28272e + " sharedContext: " + eGLContext + " version:" + i18);
            if (surface == null) {
                aVar.f28273f = aVar.f28274g.eglCreatePbufferSurface(aVar.f28271d, aVar.f28275h, new int[]{12375, aVar.f28269b, 12374, aVar.f28270c, 12344});
            } else {
                try {
                    aVar.f28273f = aVar.f28274g.eglCreateWindowSurface(aVar.f28271d, aVar.f28275h, surface, null);
                } catch (Throwable th6) {
                    throw new d(aVar.f28274g.eglGetError(), "", th6);
                }
            }
            if (aVar.f28273f == EGL10.EGL_NO_SURFACE) {
                aVar.h();
            }
            EGL10 egl102 = aVar.f28274g;
            EGLDisplay eGLDisplay = aVar.f28271d;
            EGLSurface eGLSurface = aVar.f28273f;
            if (!egl102.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, aVar.f28272e)) {
                aVar.h();
            }
            return aVar;
        } catch (d e16) {
            aVar.c();
            throw e16;
        }
    }

    private void g() throws d {
        if (this.f28273f != EGL10.EGL_NO_SURFACE) {
            d();
            if (!this.f28274g.eglDestroySurface(this.f28271d, this.f28273f)) {
                h();
            }
            this.f28273f = EGL10.EGL_NO_SURFACE;
        }
    }

    private void h() throws d {
        int iEglGetError = this.f28274g.eglGetError();
        if (iEglGetError != 12288) {
            throw new d(iEglGetError);
        }
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final void b() throws d {
        EGL10 egl10 = this.f28274g;
        EGLDisplay eGLDisplay = this.f28271d;
        EGLSurface eGLSurface = this.f28273f;
        if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f28272e)) {
            return;
        }
        h();
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final void c() throws d {
        if (this.f28271d != EGL10.EGL_NO_DISPLAY) {
            d();
            g();
            if (this.f28272e != EGL10.EGL_NO_CONTEXT) {
                LiteavLog.i(this.f28268a, "destroy eglContext " + this.f28272e);
                this.f28274g.eglDestroyContext(this.f28271d, this.f28272e);
                this.f28272e = EGL10.EGL_NO_CONTEXT;
            }
            this.f28274g.eglTerminate(this.f28271d);
        }
        this.f28271d = EGL10.EGL_NO_DISPLAY;
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final void d() {
        EGLDisplay eGLDisplay = this.f28271d;
        if (eGLDisplay != EGL10.EGL_NO_DISPLAY) {
            EGL10 egl10 = this.f28274g;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        }
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final Size e() {
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        return (this.f28274g.eglQuerySurface(this.f28271d, this.f28273f, 12375, iArr) && this.f28274g.eglQuerySurface(this.f28271d, this.f28273f, 12374, iArr2)) ? new Size(iArr[0], iArr2[0]) : new Size(0, 0);
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final /* bridge */ /* synthetic */ EGLContext f() {
        return this.f28272e;
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final void a() throws d {
        GLES20.glFinish();
        if (this.f28274g.eglSwapBuffers(this.f28271d, this.f28273f)) {
            return;
        }
        h();
    }

    private EGLContext a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i16, EGLContext eGLContext) throws d {
        int[] iArr = {12440, i16, 12344};
        if (eGLContext == null) {
            eGLContext = EGL10.EGL_NO_CONTEXT;
        }
        EGLContext eGLContextEglCreateContext = this.f28274g.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        h();
        return eGLContextEglCreateContext;
    }
}
