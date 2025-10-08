package l85;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final c f296746a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static e f296747b = new b();

    @Override // l85.e
    public EGLSurface a(EGLDisplay mEGLDisplay, Object obj) {
        o.g(mEGLDisplay, "mEGLDisplay");
        return f296747b.a(mEGLDisplay, obj);
    }

    @Override // l85.e
    public boolean b(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        return f296747b.b(eGLDisplay, eGLSurface);
    }

    @Override // l85.e
    public void c(d env) {
        o.g(env, "env");
        f296747b.c(env);
    }

    @Override // l85.e
    public int d(String vertexShaderSource, String fragmentShaderSource) {
        o.g(vertexShaderSource, "vertexShaderSource");
        o.g(fragmentShaderSource, "fragmentShaderSource");
        return f296747b.d(vertexShaderSource, fragmentShaderSource);
    }

    @Override // l85.e
    public f e(boolean z16) {
        return f296747b.e(z16);
    }

    @Override // l85.e
    public d f(Surface surface, SurfaceTexture surfaceTexture, int i16, int i17, EGLContext eGLContext) {
        return f296747b.f(surface, surfaceTexture, i16, i17, eGLContext);
    }
}
