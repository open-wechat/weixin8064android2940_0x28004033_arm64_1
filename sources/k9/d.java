package k9;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.video.DummySurface;

/* loaded from: classes13.dex */
public class d extends HandlerThread implements SurfaceTexture.OnFrameAvailableListener, Handler.Callback {

    /* renamed from: d */
    public final int[] f287725d;

    /* renamed from: e */
    public EGLDisplay f287726e;

    /* renamed from: f */
    public EGLContext f287727f;

    /* renamed from: g */
    public EGLSurface f287728g;

    /* renamed from: h */
    public Handler f287729h;

    /* renamed from: i */
    public SurfaceTexture f287730i;

    /* renamed from: m */
    public Error f287731m;

    /* renamed from: n */
    public RuntimeException f287732n;

    /* renamed from: o */
    public DummySurface f287733o;

    public d() {
        super("dummySurface");
        this.f287725d = new int[1];
    }

    public final void b(boolean z16) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f287726e = eGLDisplayEglGetDisplay;
        j9.a.e(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        j9.a.e(EGL14.eglInitialize(this.f287726e, iArr, 0, iArr, 1), "eglInitialize failed");
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        j9.a.e(EGL14.eglChooseConfig(this.f287726e, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] > 0 && eGLConfigArr[0] != null, "eglChooseConfig failed");
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f287726e, eGLConfig, EGL14.EGL_NO_CONTEXT, z16 ? new int[]{12440, 2, 12992, 1, 12344} : new int[]{12440, 2, 12344}, 0);
        this.f287727f = eGLContextEglCreateContext;
        j9.a.e(eGLContextEglCreateContext != null, "eglCreateContext failed");
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f287726e, eGLConfig, z16 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
        this.f287728g = eGLSurfaceEglCreatePbufferSurface;
        j9.a.e(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        EGLDisplay eGLDisplay = this.f287726e;
        EGLSurface eGLSurface = this.f287728g;
        j9.a.e(EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f287727f), "eglMakeCurrent failed");
        int[] iArr3 = this.f287725d;
        GLES20.glGenTextures(1, iArr3, 0);
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
        this.f287730i = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.f287733o = new DummySurface(this, this.f287730i, z16, null);
    }

    public final void c() {
        try {
            SurfaceTexture surfaceTexture = this.f287730i;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f287725d, 0);
            }
        } finally {
            EGLSurface eGLSurface = this.f287728g;
            if (eGLSurface != null) {
                EGL14.eglDestroySurface(this.f287726e, eGLSurface);
            }
            EGLContext eGLContext = this.f287727f;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f287726e, eGLContext);
            }
            this.f287728g = null;
            this.f287727f = null;
            this.f287726e = null;
            this.f287733o = null;
            this.f287730i = null;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        try {
            if (i16 != 1) {
                if (i16 == 2) {
                    this.f287730i.updateTexImage();
                    return true;
                }
                if (i16 != 3) {
                    return true;
                }
                try {
                    c();
                } catch (Throwable unused) {
                }
                quit();
                return true;
            }
            try {
                b(message.arg1 != 0);
                synchronized (this) {
                    notify();
                }
            } catch (Error e16) {
                this.f287731m = e16;
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e17) {
                this.f287732n = e17;
                synchronized (this) {
                    notify();
                }
            }
            return true;
        } catch (Throwable th6) {
            synchronized (this) {
                notify();
                throw th6;
            }
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f287729h.sendEmptyMessage(2);
    }
}
