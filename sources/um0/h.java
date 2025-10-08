package um0;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public EGLDisplay f374256a;

    /* renamed from: b, reason: collision with root package name */
    public EGLSurface f374257b;

    /* renamed from: c, reason: collision with root package name */
    public EGLContext f374258c;

    /* renamed from: d, reason: collision with root package name */
    public EGLContext f374259d;

    public h(EGLDisplay disPlay, EGLSurface eGLSurface, EGLContext eglContext) {
        kotlin.jvm.internal.o.g(disPlay, "disPlay");
        kotlin.jvm.internal.o.g(eglContext, "eglContext");
        this.f374256a = disPlay;
        this.f374257b = eGLSurface;
        this.f374258c = eglContext;
    }
}
