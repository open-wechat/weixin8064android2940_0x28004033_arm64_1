package m95;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final EGLDisplay f303665a;

    /* renamed from: b, reason: collision with root package name */
    public final EGLSurface f303666b;

    /* renamed from: c, reason: collision with root package name */
    public final EGLContext f303667c;

    public d(EGLDisplay display, EGLSurface eGLSurface, EGLContext eglContext) {
        o.g(display, "display");
        o.g(eglContext, "eglContext");
        this.f303665a = display;
        this.f303666b = eGLSurface;
        this.f303667c = eglContext;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f303665a, dVar.f303665a) && o.b(this.f303666b, dVar.f303666b) && o.b(this.f303667c, dVar.f303667c);
    }

    public int hashCode() {
        int iHashCode = this.f303665a.hashCode() * 31;
        EGLSurface eGLSurface = this.f303666b;
        return ((iHashCode + (eGLSurface == null ? 0 : eGLSurface.hashCode())) * 31) + this.f303667c.hashCode();
    }

    public String toString() {
        return "GLEnv(display=" + this.f303665a + ", eglSurface=" + this.f303666b + ", eglContext=" + this.f303667c + ')';
    }
}
