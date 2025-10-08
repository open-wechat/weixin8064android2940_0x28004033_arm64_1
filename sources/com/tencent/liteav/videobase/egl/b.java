package com.tencent.liteav.videobase.egl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import org.webrtc.EglBase;

/* loaded from: classes13.dex */
public final class b implements e<EGLContext> {

    /* renamed from: h */
    private static final int[] f28276h = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};

    /* renamed from: i */
    private static final int[] f28277i = {12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};

    /* renamed from: d */
    private final int f28281d;

    /* renamed from: e */
    private final int f28282e;

    /* renamed from: f */
    private EGLConfig f28283f = null;

    /* renamed from: a */
    EGLDisplay f28278a = EGL14.EGL_NO_DISPLAY;

    /* renamed from: g */
    private EGLContext f28284g = EGL14.EGL_NO_CONTEXT;

    /* renamed from: b */
    EGLSurface f28279b = EGL14.EGL_NO_SURFACE;

    /* renamed from: c */
    private final String f28280c = "EGL14Helper@" + hashCode();

    private b(int i16, int i17) {
        this.f28281d = i16;
        this.f28282e = i17;
    }

    public static b a(EGLContext eGLContext, Surface surface, int i16, int i17) throws d {
        int i18;
        b bVar = new b(i16, i17);
        try {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            bVar.f28278a = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                LiteavLog.e(bVar.f28280c, "unable to get EGL14 display");
                throw new d(0);
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                bVar.f28278a = null;
                LiteavLog.e(bVar.f28280c, "unable to initialize EGL14");
                throw new d(0);
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!EGL14.eglChooseConfig(bVar.f28278a, surface == null ? f28277i : f28276h, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                throw new d(0);
            }
            bVar.f28283f = eGLConfigArr[0];
            if (LiteavSystemInfo.getSystemOSVersionInt() >= 18) {
                try {
                    bVar.f28284g = a(bVar.f28278a, bVar.f28283f, 2, eGLContext);
                } catch (d unused) {
                    LiteavLog.i(bVar.f28280c, "failed to create EGLContext of OpenGL ES 2.0, try 3.0");
                    bVar.f28284g = a(bVar.f28278a, bVar.f28283f, 3, eGLContext);
                    i18 = 3;
                }
            } else {
                bVar.f28284g = a(bVar.f28278a, bVar.f28283f, 2, eGLContext);
            }
            i18 = 2;
            LiteavLog.i(bVar.f28280c, "create eglContext " + bVar.f28284g + " sharedContext: " + eGLContext + " version:" + i18);
            if (surface == null) {
                bVar.f28279b = EGL14.eglCreatePbufferSurface(bVar.f28278a, bVar.f28283f, new int[]{12375, bVar.f28281d, 12374, bVar.f28282e, 12344}, 0);
            } else {
                try {
                    bVar.f28279b = EGL14.eglCreateWindowSurface(bVar.f28278a, bVar.f28283f, surface, new int[]{12344}, 0);
                } catch (Throwable th6) {
                    throw new d(EGL14.eglGetError(), "", th6);
                }
            }
            g();
            EGLDisplay eGLDisplay = bVar.f28278a;
            EGLSurface eGLSurface = bVar.f28279b;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, bVar.f28284g)) {
                g();
            }
            return bVar;
        } catch (d e16) {
            bVar.c();
            throw e16;
        }
    }

    private static void g() throws d {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            throw new d(iEglGetError);
        }
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final void b() throws d {
        EGLDisplay eGLDisplay = this.f28278a;
        EGLSurface eGLSurface = this.f28279b;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f28284g)) {
            return;
        }
        g();
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final void c() {
        EGLDisplay eGLDisplay = this.f28278a;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGLSurface eGLSurface2 = this.f28279b;
            if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.f28278a, eGLSurface2);
                this.f28279b = EGL14.EGL_NO_SURFACE;
            }
            if (this.f28284g != EGL14.EGL_NO_CONTEXT) {
                LiteavLog.i(this.f28280c, "destroy eglContext " + this.f28284g);
                EGL14.eglDestroyContext(this.f28278a, this.f28284g);
                this.f28284g = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f28278a);
        }
        this.f28278a = EGL14.EGL_NO_DISPLAY;
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final void d() {
        EGLDisplay eGLDisplay = this.f28278a;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        }
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final Size e() {
        int[] iArr = new int[2];
        return (EGL14.eglQuerySurface(this.f28278a, this.f28279b, 12375, iArr, 0) && EGL14.eglQuerySurface(this.f28278a, this.f28279b, 12374, iArr, 1)) ? new Size(iArr[0], iArr[1]) : new Size(0, 0);
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final /* bridge */ /* synthetic */ EGLContext f() {
        return this.f28284g;
    }

    @Override // com.tencent.liteav.videobase.egl.e
    public final void a() throws d {
        GLES20.glFinish();
        if (EGL14.eglSwapBuffers(this.f28278a, this.f28279b)) {
            return;
        }
        g();
    }

    private static EGLContext a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i16, EGLContext eGLContext) throws d {
        int[] iArr = {12440, i16, 12344};
        if (eGLContext == null) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr, 0);
        g();
        return eGLContextEglCreateContext;
    }
}
