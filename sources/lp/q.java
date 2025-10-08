package lp;

import android.opengl.EGL14;
import android.view.SurfaceHolder;
import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes11.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public long f298980a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f298981b;

    /* renamed from: c, reason: collision with root package name */
    public EGL10 f298982c;

    /* renamed from: d, reason: collision with root package name */
    public EGLDisplay f298983d;

    /* renamed from: e, reason: collision with root package name */
    public EGLSurface f298984e;

    /* renamed from: f, reason: collision with root package name */
    public EGLConfig f298985f;

    /* renamed from: g, reason: collision with root package name */
    public EGLContext f298986g;

    /* renamed from: h, reason: collision with root package name */
    public EGLSurface f298987h;

    public q(WeakReference weakReference) {
        this.f298981b = weakReference;
    }

    public static String d(String str, int i16) {
        String str2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" failed: ");
        switch (i16) {
            case 12288:
                str2 = "EGL_SUCCESS";
                break;
            case 12289:
                str2 = "EGL_NOT_INITIALIZED";
                break;
            case 12290:
                str2 = "EGL_BAD_ACCESS";
                break;
            case 12291:
                str2 = "EGL_BAD_ALLOC";
                break;
            case 12292:
                str2 = "EGL_BAD_ATTRIBUTE";
                break;
            case 12293:
                str2 = "EGL_BAD_CONFIG";
                break;
            case 12294:
                str2 = "EGL_BAD_CONTEXT";
                break;
            case 12295:
                str2 = "EGL_BAD_CURRENT_SURFACE";
                break;
            case 12296:
                str2 = "EGL_BAD_DISPLAY";
                break;
            case 12297:
                str2 = "EGL_BAD_MATCH";
                break;
            case 12298:
                str2 = "EGL_BAD_NATIVE_PIXMAP";
                break;
            case 12299:
                str2 = "EGL_BAD_NATIVE_WINDOW";
                break;
            case 12300:
                str2 = "EGL_BAD_PARAMETER";
                break;
            case 12301:
                str2 = "EGL_BAD_SURFACE";
                break;
            case 12302:
                str2 = "EGL_CONTEXT_LOST";
                break;
            default:
                str2 = "0x" + Integer.toHexString(i16);
                break;
        }
        sb6.append(str2);
        return sb6.toString();
    }

    public static void f(String str, int i16) {
        String strD = d(str, i16);
        kp.h.a("MicroMsg.GLThread", "throwEglException tid=" + Thread.currentThread().getId() + " " + strD, new Object[0]);
        throw new RuntimeException(strD);
    }

    public boolean a() {
        EGLSurface eGLSurfaceEglCreateWindowSurface;
        kp.h.d("MicroMsg.GLThread", "createSurface()  tid=" + Thread.currentThread().getId(), new Object[0]);
        if (this.f298982c == null) {
            throw new RuntimeException("egl not initialized");
        }
        if (this.f298983d == null) {
            throw new RuntimeException("eglDisplay not initialized");
        }
        if (this.f298985f == null) {
            throw new RuntimeException("mEglConfig not initialized");
        }
        b();
        GameGLSurfaceView gameGLSurfaceView = (GameGLSurfaceView) this.f298981b.get();
        if (gameGLSurfaceView != null) {
            p pVar = gameGLSurfaceView.f61791n;
            EGL10 egl10 = this.f298982c;
            EGLDisplay eGLDisplay = this.f298983d;
            EGLConfig eGLConfig = this.f298985f;
            SurfaceHolder holder = gameGLSurfaceView.getHolder();
            ((m) pVar).getClass();
            try {
                eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, holder, null);
            } catch (IllegalArgumentException e16) {
                kp.h.a("MicroMsg.GameGLSurfaceView", "eglCreateWindowSurface", e16);
                eGLSurfaceEglCreateWindowSurface = null;
            }
            this.f298984e = eGLSurfaceEglCreateWindowSurface;
        } else {
            this.f298984e = null;
        }
        EGLSurface eGLSurface = this.f298984e;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            if (this.f298982c.eglGetError() == 12299) {
                kp.h.a("MicroMsg.GLThread", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.", new Object[0]);
            }
            return false;
        }
        if (!this.f298982c.eglMakeCurrent(this.f298983d, eGLSurface, eGLSurface, this.f298986g)) {
            kp.h.d("EGLHelper", d("eglMakeCurrent", this.f298982c.eglGetError()), new Object[0]);
            return false;
        }
        EGLSurface eGLSurface2 = this.f298987h;
        if (eGLSurface2 == null) {
            return true;
        }
        this.f298982c.eglDestroySurface(this.f298983d, eGLSurface2);
        this.f298987h = null;
        return true;
    }

    public final void b() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.f298984e;
        if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            return;
        }
        this.f298982c.eglMakeCurrent(this.f298983d, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        GameGLSurfaceView gameGLSurfaceView = (GameGLSurfaceView) this.f298981b.get();
        if (gameGLSurfaceView != null) {
            p pVar = gameGLSurfaceView.f61791n;
            EGL10 egl10 = this.f298982c;
            EGLDisplay eGLDisplay = this.f298983d;
            EGLSurface eGLSurface3 = this.f298984e;
            ((m) pVar).getClass();
            egl10.eglDestroySurface(eGLDisplay, eGLSurface3);
        }
        this.f298984e = null;
    }

    public void c() {
        kp.h.d("MicroMsg.GLThread", "finish() tid=" + Thread.currentThread().getId(), new Object[0]);
        if (this.f298986g != null) {
            GameGLSurfaceView gameGLSurfaceView = (GameGLSurfaceView) this.f298981b.get();
            if (gameGLSurfaceView != null) {
                o oVar = gameGLSurfaceView.f61790m;
                EGL10 egl10 = this.f298982c;
                EGLDisplay eGLDisplay = this.f298983d;
                EGLContext eGLContext = this.f298986g;
                ((l) oVar).getClass();
                kp.h.b("MicroMsg.GLThread", " destroyContext tid=" + Thread.currentThread().getId(), new Object[0]);
                if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                    kp.h.a("MicroMsg.GLThread", "display:" + eGLDisplay + " context: " + eGLContext, new Object[0]);
                    f("eglDestroyContex", egl10.eglGetError());
                    throw null;
                }
            }
            this.f298986g = null;
        }
        EGLDisplay eGLDisplay2 = this.f298983d;
        if (eGLDisplay2 != null) {
            this.f298982c.eglTerminate(eGLDisplay2);
            this.f298983d = null;
        }
    }

    public void e() {
        EGLConfig eGLConfig;
        int i16;
        kp.h.d("MicroMsg.GLThread", "start() tid=" + Thread.currentThread().getId(), new Object[0]);
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f298982c = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f298983d = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            throw new RuntimeException("eglGetDisplay failed");
        }
        if (!this.f298982c.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            throw new RuntimeException("eglInitialize failed");
        }
        GameGLSurfaceView gameGLSurfaceView = (GameGLSurfaceView) this.f298981b.get();
        if (gameGLSurfaceView == null) {
            this.f298985f = null;
            this.f298986g = null;
            kp.h.d("MicroMsg.GameGLSurfaceView", "alvinluo EglHelper start but view is null and set mEglConfig = null, mEglContext = null", new Object[0]);
        } else {
            n nVar = gameGLSurfaceView.f61789i;
            EGL10 egl102 = this.f298982c;
            EGLDisplay eGLDisplay = this.f298983d;
            j jVar = (j) nVar;
            int[] iArr = new int[1];
            if (!egl102.eglChooseConfig(eGLDisplay, jVar.f298971a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i17 = iArr[0];
            if (i17 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i17];
            int i18 = i17;
            if (!egl102.eglChooseConfig(eGLDisplay, jVar.f298971a, eGLConfigArr, i17, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            k kVar = (k) jVar;
            int i19 = 0;
            while (true) {
                if (i19 >= i18) {
                    eGLConfig = null;
                    break;
                }
                EGLConfig eGLConfig2 = eGLConfigArr[i19];
                int i26 = i19;
                int iA = kVar.a(egl102, eGLDisplay, eGLConfig2, 12325, 0);
                int iA2 = kVar.a(egl102, eGLDisplay, eGLConfig2, 12326, 0);
                if (iA >= kVar.f298977g && iA2 >= kVar.f298978h) {
                    int iA3 = kVar.a(egl102, eGLDisplay, eGLConfig2, 12324, 0);
                    int iA4 = kVar.a(egl102, eGLDisplay, eGLConfig2, 12323, 0);
                    int iA5 = kVar.a(egl102, eGLDisplay, eGLConfig2, 12322, 0);
                    i16 = i18;
                    int iA6 = kVar.a(egl102, eGLDisplay, eGLConfig2, 12321, 0);
                    if (iA3 == kVar.f298973c && iA4 == kVar.f298974d && iA5 == kVar.f298975e && iA6 == kVar.f298976f) {
                        eGLConfig = eGLConfig2;
                        break;
                    }
                } else {
                    i16 = i18;
                }
                i19 = i26 + 1;
                i18 = i16;
            }
            if (eGLConfig == null) {
                throw new IllegalArgumentException("No config chosen");
            }
            this.f298985f = eGLConfig;
            kp.h.b("MicroMsg.GameGLSurfaceView", "alvinluo EglHelper start chooseConfig end config: %s, display: %s", Integer.valueOf(eGLConfig.hashCode()), Integer.valueOf(this.f298983d.hashCode()));
            o oVar = gameGLSurfaceView.f61790m;
            EGL10 egl103 = this.f298982c;
            EGLDisplay eGLDisplay2 = this.f298983d;
            EGLConfig eGLConfig3 = this.f298985f;
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            l lVar = (l) oVar;
            lVar.getClass();
            kp.h.b("MicroMsg.GLThread", "createContext", new Object[0]);
            int i27 = lVar.f298979a.f61794q;
            int[] iArr2 = {12440, i27, 12344};
            if (i27 == 0) {
                iArr2 = null;
            }
            this.f298986g = egl103.eglCreateContext(eGLDisplay2, eGLConfig3, eGLContext, iArr2);
            kp.h.b("MicroMsg.GameGLSurfaceView", "alvinluo EglHelper start createContext end", new Object[0]);
        }
        EGLContext eGLContext2 = this.f298986g;
        if (eGLContext2 == null || eGLContext2 == EGL10.EGL_NO_CONTEXT) {
            this.f298986g = null;
            f("createContext", this.f298982c.eglGetError());
            throw null;
        }
        kp.h.d("MicroMsg.GLThread", "createContext " + this.f298986g + " tid=" + Thread.currentThread().getId(), new Object[0]);
        EGLSurface eGLSurfaceEglCreatePbufferSurface = this.f298982c.eglCreatePbufferSurface(this.f298983d, this.f298985f, new int[]{12375, 16, 12374, 16, 12344});
        this.f298987h = eGLSurfaceEglCreatePbufferSurface;
        this.f298982c.eglMakeCurrent(this.f298983d, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, this.f298986g);
        this.f298980a = EGL14.eglGetCurrentContext().getNativeHandle();
        this.f298984e = null;
    }
}
