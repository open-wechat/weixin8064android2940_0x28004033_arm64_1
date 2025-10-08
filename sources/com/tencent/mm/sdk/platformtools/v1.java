package com.tencent.mm.sdk.platformtools;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public class v1 {

    /* renamed from: a, reason: collision with root package name */
    public int f182551a = 2048;

    /* renamed from: b, reason: collision with root package name */
    public EGLDisplay f182552b;

    /* renamed from: c, reason: collision with root package name */
    public EGLSurface f182553c;

    /* renamed from: d, reason: collision with root package name */
    public EGLContext f182554d;

    public v1(t1 t1Var) {
        m2.j("MicroMsg.GPU_TAG", "pennqin, init Help30Impl.", null);
    }

    public final void a() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f182552b = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            m2.e("MicroMsg.GPU_TAG", "EGL_NO_DISPLAY", null);
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            m2.e("MicroMsg.GPU_TAG", "eglInitialize", null);
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGLDisplay eGLDisplay = this.f182552b;
        EGL14.eglChooseConfig(eGLDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        this.f182554d = EGL14.eglCreateContext(this.f182552b, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f182552b, eGLConfigArr[0], new int[]{12344}, 0);
        this.f182553c = eGLSurfaceEglCreatePbufferSurface;
        EGL14.eglMakeCurrent(this.f182552b, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, this.f182554d);
    }

    public final void b() {
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        EGLDisplay eGLDisplay2 = this.f182552b;
        if (eGLDisplay != eGLDisplay2) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(this.f182552b, this.f182553c);
            EGL14.eglDestroyContext(this.f182552b, this.f182554d);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f182552b);
        }
        this.f182552b = EGL14.EGL_NO_DISPLAY;
        this.f182554d = EGL14.EGL_NO_CONTEXT;
        this.f182553c = EGL14.EGL_NO_SURFACE;
    }
}
