package uo1;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f374628a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f374629b;

    /* renamed from: c, reason: collision with root package name */
    public EGLSurface f374630c;

    /* renamed from: d, reason: collision with root package name */
    public EGLDisplay f374631d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f374632e;

    public b(String username, WeakReference wInfoHolder, EGLSurface eGLSurface, EGLDisplay eglDisplay, boolean z16, int i16, i iVar) {
        eGLSurface = (i16 & 4) != 0 ? null : eGLSurface;
        if ((i16 & 8) != 0) {
            eglDisplay = EGL14.EGL_NO_DISPLAY;
            o.f(eglDisplay, "EGL_NO_DISPLAY");
        }
        z16 = (i16 & 16) != 0 ? true : z16;
        o.g(username, "username");
        o.g(wInfoHolder, "wInfoHolder");
        o.g(eglDisplay, "eglDisplay");
        this.f374628a = username;
        this.f374629b = wInfoHolder;
        this.f374630c = eGLSurface;
        this.f374631d = eglDisplay;
        this.f374632e = z16;
    }

    public final c a() {
        return (c) this.f374629b.get();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f374628a, bVar.f374628a) && o.b(this.f374629b, bVar.f374629b) && o.b(this.f374630c, bVar.f374630c) && o.b(this.f374631d, bVar.f374631d) && this.f374632e == bVar.f374632e;
    }

    public int hashCode() {
        int iHashCode = ((this.f374628a.hashCode() * 31) + this.f374629b.hashCode()) * 31;
        EGLSurface eGLSurface = this.f374630c;
        return ((((iHashCode + (eGLSurface == null ? 0 : eGLSurface.hashCode())) * 31) + this.f374631d.hashCode()) * 31) + Boolean.hashCode(this.f374632e);
    }

    public String toString() {
        return "RenderTarget(username=" + this.f374628a + ", wInfoHolder=" + this.f374629b + ", surface=" + this.f374630c + ", eglDisplay=" + this.f374631d + ", inUse=" + this.f374632e + ')';
    }
}
