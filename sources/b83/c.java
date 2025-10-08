package b83;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f13043a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f13044b;

    /* renamed from: c, reason: collision with root package name */
    public EGLSurface f13045c;

    /* renamed from: d, reason: collision with root package name */
    public EGLDisplay f13046d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f13047e;

    public c(String username, WeakReference wInfoHolder, EGLSurface eGLSurface, EGLDisplay eglDisplay, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        eGLSurface = (i16 & 4) != 0 ? null : eGLSurface;
        if ((i16 & 8) != 0) {
            eglDisplay = EGL14.EGL_NO_DISPLAY;
            kotlin.jvm.internal.o.f(eglDisplay, "EGL_NO_DISPLAY");
        }
        z16 = (i16 & 16) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(wInfoHolder, "wInfoHolder");
        kotlin.jvm.internal.o.g(eglDisplay, "eglDisplay");
        this.f13043a = username;
        this.f13044b = wInfoHolder;
        this.f13045c = eGLSurface;
        this.f13046d = eglDisplay;
        this.f13047e = z16;
    }

    public final d a() {
        return (d) this.f13044b.get();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f13043a, cVar.f13043a) && kotlin.jvm.internal.o.b(this.f13044b, cVar.f13044b) && kotlin.jvm.internal.o.b(this.f13045c, cVar.f13045c) && kotlin.jvm.internal.o.b(this.f13046d, cVar.f13046d) && this.f13047e == cVar.f13047e;
    }

    public int hashCode() {
        int iHashCode = ((this.f13043a.hashCode() * 31) + this.f13044b.hashCode()) * 31;
        EGLSurface eGLSurface = this.f13045c;
        return ((((iHashCode + (eGLSurface == null ? 0 : eGLSurface.hashCode())) * 31) + this.f13046d.hashCode()) * 31) + Boolean.hashCode(this.f13047e);
    }

    public String toString() {
        return "RenderTarget(username=" + this.f13043a + ", wInfoHolder=" + this.f13044b + ", surface=" + this.f13045c + ", eglDisplay=" + this.f13046d + ", inUse=" + this.f13047e + ')';
    }
}
