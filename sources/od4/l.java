package od4;

import android.graphics.SurfaceTexture;
import com.tencent.mm.plugin.voip.video.GLTextureView;
import java.lang.ref.WeakReference;
import java.util.Objects;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes11.dex */
public class l {

    /* renamed from: a */
    public final WeakReference f318814a;

    /* renamed from: b */
    public EGL10 f318815b;

    /* renamed from: c */
    public EGLDisplay f318816c;

    /* renamed from: d */
    public EGLSurface f318817d;

    /* renamed from: e */
    public EGLConfig f318818e;

    /* renamed from: f */
    public EGLContext f318819f;

    public l(WeakReference weakReference) {
        this.f318814a = weakReference;
    }

    public static String c(String str, int i16) {
        return str + " failed: " + i16;
    }

    public boolean a() {
        Thread.currentThread().getId();
        if (this.f318815b == null) {
            throw new RuntimeException("egl not initialized");
        }
        if (this.f318816c == null) {
            throw new RuntimeException("eglDisplay not initialized");
        }
        if (this.f318818e == null) {
            throw new RuntimeException("eglConfig not initialized");
        }
        b();
        GLTextureView gLTextureView = (GLTextureView) this.f318814a.get();
        EGLSurface eGLSurfaceEglCreateWindowSurface = null;
        if (gLTextureView == null || gLTextureView.getSurfaceTexture() == null) {
            this.f318817d = null;
        } else {
            k kVar = gLTextureView.f166994m;
            EGL10 egl10 = this.f318815b;
            EGLDisplay eGLDisplay = this.f318816c;
            EGLConfig eGLConfig = this.f318818e;
            SurfaceTexture surfaceTexture = gLTextureView.getSurfaceTexture();
            ((h) kVar).getClass();
            try {
                eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, surfaceTexture, null);
            } catch (IllegalArgumentException unused) {
                n nVar = GLTextureView.f166987r;
            }
            this.f318817d = eGLSurfaceEglCreateWindowSurface;
        }
        EGLSurface eGLSurface = this.f318817d;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            this.f318815b.eglGetError();
            return false;
        }
        if (this.f318815b.eglMakeCurrent(this.f318816c, eGLSurface, eGLSurface, this.f318819f)) {
            return true;
        }
        c("eglMakeCurrent", this.f318815b.eglGetError());
        return false;
    }

    public final void b() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.f318817d;
        if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            return;
        }
        this.f318815b.eglMakeCurrent(this.f318816c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        GLTextureView gLTextureView = (GLTextureView) this.f318814a.get();
        if (gLTextureView != null) {
            k kVar = gLTextureView.f166994m;
            EGL10 egl10 = this.f318815b;
            EGLDisplay eGLDisplay = this.f318816c;
            EGLSurface eGLSurface3 = this.f318817d;
            ((h) kVar).getClass();
            egl10.eglDestroySurface(eGLDisplay, eGLSurface3);
        }
        this.f318817d = null;
    }

    public void d() {
        Thread.currentThread().getId();
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f318815b = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f318816c = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            throw new RuntimeException("eglGetDisplay failed");
        }
        if (!this.f318815b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            throw new RuntimeException("eglInitialize failed");
        }
        GLTextureView gLTextureView = (GLTextureView) this.f318814a.get();
        if (gLTextureView == null) {
            this.f318818e = null;
            this.f318819f = null;
        } else {
            EGLConfig eGLConfigChooseConfig = gLTextureView.f166992h.chooseConfig(this.f318815b, this.f318816c);
            this.f318818e = eGLConfigChooseConfig;
            this.f318819f = gLTextureView.f166993i.createContext(this.f318815b, this.f318816c, eGLConfigChooseConfig);
        }
        EGLContext eGLContext = this.f318819f;
        if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
            this.f318819f = null;
            String strC = c("createContext", this.f318815b.eglGetError());
            Thread.currentThread().getId();
            throw new RuntimeException(strC);
        }
        Objects.toString(eGLContext);
        Thread.currentThread().getId();
        this.f318817d = null;
    }
}
