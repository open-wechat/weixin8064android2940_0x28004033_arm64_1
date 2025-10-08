package com.tencent.matrix.openglleak.utils;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;

/* loaded from: classes13.dex */
public abstract class EGLHelper {

    /* renamed from: a, reason: collision with root package name */
    public static EGLDisplay f34334a;

    /* renamed from: b, reason: collision with root package name */
    public static EGLConfig f34335b;

    /* renamed from: c, reason: collision with root package name */
    public static EGLContext f34336c;

    /* renamed from: d, reason: collision with root package name */
    public static EGLSurface f34337d;

    public static EGLContext a() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        f34334a = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            return null;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(f34334a, iArr, 0, iArr, 1)) {
            return null;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(f34334a, new int[]{12324, 8, 12323, 8, 12322, 8, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return null;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        f34335b = eGLConfig;
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(f34334a, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        f34336c = eGLContextEglCreateContext;
        if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
            return null;
        }
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(f34334a, f34335b, new int[]{12375, 64, 12374, 64, 12344}, 0);
        f34337d = eGLSurfaceEglCreatePbufferSurface;
        if (eGLSurfaceEglCreatePbufferSurface == EGL14.EGL_NO_SURFACE) {
            return null;
        }
        EGLDisplay eGLDisplay = f34334a;
        EGLSurface eGLSurface = f34337d;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, f34336c)) {
            return null;
        }
        GLES20.glFlush();
        return f34336c;
    }
}
