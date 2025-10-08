package h85;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f259935a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f259936b;

    /* renamed from: c, reason: collision with root package name */
    public EGLSurface f259937c;

    /* renamed from: d, reason: collision with root package name */
    public EGLDisplay f259938d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f259939e;

    public g(int i16, WeakReference wInfoHolder, EGLSurface eGLSurface, EGLDisplay eglDisplay, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        eGLSurface = (i17 & 4) != 0 ? null : eGLSurface;
        if ((i17 & 8) != 0) {
            eglDisplay = EGL14.EGL_NO_DISPLAY;
            o.f(eglDisplay, "EGL_NO_DISPLAY");
        }
        z16 = (i17 & 16) != 0 ? true : z16;
        o.g(wInfoHolder, "wInfoHolder");
        o.g(eglDisplay, "eglDisplay");
        this.f259935a = i16;
        this.f259936b = wInfoHolder;
        this.f259937c = eGLSurface;
        this.f259938d = eglDisplay;
        this.f259939e = z16;
    }

    public final h a() {
        return (h) this.f259936b.get();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f259935a == gVar.f259935a && o.b(this.f259936b, gVar.f259936b) && o.b(this.f259937c, gVar.f259937c) && o.b(this.f259938d, gVar.f259938d) && this.f259939e == gVar.f259939e;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f259935a) * 31) + this.f259936b.hashCode()) * 31;
        EGLSurface eGLSurface = this.f259937c;
        return ((((iHashCode + (eGLSurface == null ? 0 : eGLSurface.hashCode())) * 31) + this.f259938d.hashCode()) * 31) + Boolean.hashCode(this.f259939e);
    }

    public String toString() {
        return "RenderTarget(key=" + this.f259935a + ", wInfoHolder=" + this.f259936b + ", surface=" + this.f259937c + ", eglDisplay=" + this.f259938d + ", inUse=" + this.f259939e + ')';
    }
}
