package l85;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final EGLDisplay f296748a;

    /* renamed from: b, reason: collision with root package name */
    public final EGLSurface f296749b;

    /* renamed from: c, reason: collision with root package name */
    public final EGLContext f296750c;

    public d(EGLDisplay display, EGLSurface eGLSurface, EGLContext eglContext) {
        o.g(display, "display");
        o.g(eglContext, "eglContext");
        this.f296748a = display;
        this.f296749b = eGLSurface;
        this.f296750c = eglContext;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f296748a, dVar.f296748a) && o.b(this.f296749b, dVar.f296749b) && o.b(this.f296750c, dVar.f296750c);
    }

    public int hashCode() {
        int iHashCode = this.f296748a.hashCode() * 31;
        EGLSurface eGLSurface = this.f296749b;
        return ((iHashCode + (eGLSurface == null ? 0 : eGLSurface.hashCode())) * 31) + this.f296750c.hashCode();
    }

    public String toString() {
        return "GLEnv(display=" + this.f296748a + ", eglSurface=" + this.f296749b + ", eglContext=" + this.f296750c + ')';
    }
}
