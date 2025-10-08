package ld0;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public EGLDisplay f297486a;

    /* renamed from: b, reason: collision with root package name */
    public EGLSurface f297487b;

    /* renamed from: c, reason: collision with root package name */
    public EGLContext f297488c;

    public a(EGLDisplay disPlay, EGLSurface eGLSurface, EGLContext eglContext) {
        kotlin.jvm.internal.o.g(disPlay, "disPlay");
        kotlin.jvm.internal.o.g(eglContext, "eglContext");
        this.f297486a = disPlay;
        this.f297487b = eGLSurface;
        this.f297488c = eglContext;
    }
}
