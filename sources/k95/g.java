package k95;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f287886a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f287887b;

    /* renamed from: c, reason: collision with root package name */
    public EGLSurface f287888c;

    /* renamed from: d, reason: collision with root package name */
    public EGLDisplay f287889d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f287890e;

    public g(int i16, WeakReference wInfoHolder, EGLSurface eGLSurface, EGLDisplay eglDisplay, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        eGLSurface = (i17 & 4) != 0 ? null : eGLSurface;
        if ((i17 & 8) != 0) {
            eglDisplay = EGL14.EGL_NO_DISPLAY;
            o.f(eglDisplay, "EGL_NO_DISPLAY");
        }
        z16 = (i17 & 16) != 0 ? true : z16;
        o.g(wInfoHolder, "wInfoHolder");
        o.g(eglDisplay, "eglDisplay");
        this.f287886a = i16;
        this.f287887b = wInfoHolder;
        this.f287888c = eGLSurface;
        this.f287889d = eglDisplay;
        this.f287890e = z16;
    }

    public final h a() {
        return (h) this.f287887b.get();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f287886a == gVar.f287886a && o.b(this.f287887b, gVar.f287887b) && o.b(this.f287888c, gVar.f287888c) && o.b(this.f287889d, gVar.f287889d) && this.f287890e == gVar.f287890e;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f287886a) * 31) + this.f287887b.hashCode()) * 31;
        EGLSurface eGLSurface = this.f287888c;
        return ((((iHashCode + (eGLSurface == null ? 0 : eGLSurface.hashCode())) * 31) + this.f287889d.hashCode()) * 31) + Boolean.hashCode(this.f287890e);
    }

    public String toString() {
        return "RenderTarget(key=" + this.f287886a + ", wInfoHolder=" + this.f287887b + ", surface=" + this.f287888c + ", eglDisplay=" + this.f287889d + ", inUse=" + this.f287890e + ')';
    }
}
