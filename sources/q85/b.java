package q85;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import kotlin.jvm.internal.o;
import l85.e;
import l85.f;
import um0.h;
import um0.i;

/* loaded from: classes13.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final b f333701a = new b();

    @Override // l85.e
    public EGLSurface a(EGLDisplay mEGLDisplay, Object obj) {
        o.g(mEGLDisplay, "mEGLDisplay");
        return i.f374260a.i(mEGLDisplay, obj);
    }

    @Override // l85.e
    public boolean b(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        return i.f374260a.v(eGLDisplay, eGLSurface);
    }

    @Override // l85.e
    public void c(l85.d env) {
        o.g(env, "env");
        i.f374260a.s(new h(env.f296748a, env.f296749b, env.f296750c));
    }

    @Override // l85.e
    public int d(String vertexShaderSource, String fragmentShaderSource) {
        o.g(vertexShaderSource, "vertexShaderSource");
        o.g(fragmentShaderSource, "fragmentShaderSource");
        return i.f374260a.r(vertexShaderSource, fragmentShaderSource);
    }

    @Override // l85.e
    public f e(boolean z16) {
        return new a(z16, 23L);
    }

    @Override // l85.e
    public l85.d f(Surface surface, SurfaceTexture surfaceTexture, int i16, int i17, EGLContext eGLContext) {
        h hVarK = i.f374260a.k(surface, surfaceTexture, i16, i17, eGLContext);
        return new l85.d(hVarK.f374256a, hVarK.f374257b, hVarK.f374258c);
    }
}
