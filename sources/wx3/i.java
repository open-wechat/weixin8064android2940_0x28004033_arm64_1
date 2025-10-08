package wx3;

import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;

/* loaded from: classes13.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f417988a;

    /* renamed from: b, reason: collision with root package name */
    public EGL10 f417989b;

    /* renamed from: c, reason: collision with root package name */
    public EGLDisplay f417990c;

    /* renamed from: d, reason: collision with root package name */
    public EGLSurface f417991d;

    /* renamed from: e, reason: collision with root package name */
    public EGLConfig f417992e;

    /* renamed from: f, reason: collision with root package name */
    public EGLContext f417993f;

    public i(WeakReference weakReference) {
        this.f417988a = weakReference;
    }

    public static String d(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("formatEglError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        String str2 = str + " failed: " + i16;
        SnsMethodCalculate.markEndTimeMs("formatEglError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        return str2;
    }

    public GL a() {
        SnsMethodCalculate.markStartTimeMs("createGL", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        GL gl6 = this.f417993f.getGL();
        GLTextureView gLTextureView = (GLTextureView) this.f417988a.get();
        if (gLTextureView != null) {
            k kVar = GLTextureView.f156168r;
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            int i16 = gLTextureView.f156176n;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            if ((i16 & 3) != 0) {
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                int i17 = gLTextureView.f156176n;
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                int i18 = (i17 & 1) == 0 ? 0 : 1;
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                int i19 = gLTextureView.f156176n;
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                gl6 = GLDebugHelper.wrap(gl6, i18, (i19 & 2) != 0 ? new m() : null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("createGL", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        return gl6;
    }

    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("createSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        if (this.f417989b == null) {
            RuntimeException runtimeException = new RuntimeException("egl not initialized");
            SnsMethodCalculate.markEndTimeMs("createSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            throw runtimeException;
        }
        if (this.f417990c == null) {
            RuntimeException runtimeException2 = new RuntimeException("eglDisplay not initialized");
            SnsMethodCalculate.markEndTimeMs("createSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            throw runtimeException2;
        }
        if (this.f417992e == null) {
            RuntimeException runtimeException3 = new RuntimeException("eglConfig not initialized");
            SnsMethodCalculate.markEndTimeMs("createSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            throw runtimeException3;
        }
        c();
        GLTextureView gLTextureView = (GLTextureView) this.f417988a.get();
        EGLSurface eGLSurfaceEglCreateWindowSurface = null;
        if (gLTextureView != null) {
            k kVar = GLTextureView.f156168r;
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            h hVar = gLTextureView.f156175m;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            EGL10 egl10 = this.f417989b;
            EGLDisplay eGLDisplay = this.f417990c;
            EGLConfig eGLConfig = this.f417992e;
            SurfaceTexture surfaceTexture = gLTextureView.getSurfaceTexture();
            ((e) hVar).getClass();
            SnsMethodCalculate.markStartTimeMs("createWindowSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$DefaultWindowSurfaceFactory");
            try {
                eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, surfaceTexture, null);
            } catch (IllegalArgumentException unused) {
                k kVar2 = GLTextureView.f156168r;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            }
            SnsMethodCalculate.markEndTimeMs("createWindowSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$DefaultWindowSurfaceFactory");
            this.f417991d = eGLSurfaceEglCreateWindowSurface;
        } else {
            this.f417991d = null;
        }
        EGLSurface eGLSurface = this.f417991d;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            this.f417989b.eglGetError();
            SnsMethodCalculate.markEndTimeMs("createSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            return false;
        }
        if (this.f417989b.eglMakeCurrent(this.f417990c, eGLSurface, eGLSurface, this.f417993f)) {
            SnsMethodCalculate.markEndTimeMs("createSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            return true;
        }
        int iEglGetError = this.f417989b.eglGetError();
        SnsMethodCalculate.markStartTimeMs("logEglErrorAsWarning", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        d("eglMakeCurrent", iEglGetError);
        SnsMethodCalculate.markEndTimeMs("logEglErrorAsWarning", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        SnsMethodCalculate.markEndTimeMs("createSurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        return false;
    }

    public final void c() {
        EGLSurface eGLSurface;
        SnsMethodCalculate.markStartTimeMs("destroySurfaceImp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        EGLSurface eGLSurface2 = this.f417991d;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            this.f417989b.eglMakeCurrent(this.f417990c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            GLTextureView gLTextureView = (GLTextureView) this.f417988a.get();
            if (gLTextureView != null) {
                k kVar = GLTextureView.f156168r;
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                h hVar = gLTextureView.f156175m;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                EGL10 egl10 = this.f417989b;
                EGLDisplay eGLDisplay = this.f417990c;
                EGLSurface eGLSurface3 = this.f417991d;
                ((e) hVar).getClass();
                SnsMethodCalculate.markStartTimeMs("destroySurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$DefaultWindowSurfaceFactory");
                egl10.eglDestroySurface(eGLDisplay, eGLSurface3);
                SnsMethodCalculate.markEndTimeMs("destroySurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$DefaultWindowSurfaceFactory");
            }
            this.f417991d = null;
        }
        SnsMethodCalculate.markEndTimeMs("destroySurfaceImp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
    }

    public void e() {
        String str;
        String str2;
        String str3;
        EGLConfig eGLConfig;
        String str4;
        EGL10 egl10;
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        EGL10 egl102 = (EGL10) EGLContext.getEGL();
        this.f417989b = egl102;
        EGLDisplay eGLDisplayEglGetDisplay = egl102.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f417990c = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            RuntimeException runtimeException = new RuntimeException("eglGetDisplay failed");
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            throw runtimeException;
        }
        if (!this.f417989b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            RuntimeException runtimeException2 = new RuntimeException("eglInitialize failed");
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            throw runtimeException2;
        }
        GLTextureView gLTextureView = (GLTextureView) this.f417988a.get();
        String str5 = "createContext";
        if (gLTextureView == null) {
            this.f417992e = null;
            this.f417993f = null;
            str = "start";
            str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper";
            str4 = "createContext";
        } else {
            k kVar = GLTextureView.f156168r;
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            f fVar = gLTextureView.f156173h;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            EGL10 egl103 = this.f417989b;
            EGLDisplay eGLDisplay = this.f417990c;
            b bVar = (b) fVar;
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("chooseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
            int[] iArr = new int[1];
            str = "start";
            if (!egl103.eglChooseConfig(eGLDisplay, bVar.f417956a, null, 0, iArr)) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("eglChooseConfig failed");
                SnsMethodCalculate.markEndTimeMs("chooseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
                throw illegalArgumentException;
            }
            int i16 = iArr[0];
            if (i16 <= 0) {
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("No configs match configSpec");
                SnsMethodCalculate.markEndTimeMs("chooseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
                throw illegalArgumentException2;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i16];
            str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper";
            int i17 = i16;
            if (!egl103.eglChooseConfig(eGLDisplay, bVar.f417956a, eGLConfigArr, i16, iArr)) {
                IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("eglChooseConfig#2 failed");
                SnsMethodCalculate.markEndTimeMs("chooseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
                throw illegalArgumentException3;
            }
            c cVar = (c) bVar;
            String str6 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$ComponentSizeChooser";
            SnsMethodCalculate.markStartTimeMs("chooseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$ComponentSizeChooser");
            int i18 = 0;
            while (true) {
                if (i18 >= i17) {
                    str3 = str5;
                    SnsMethodCalculate.markEndTimeMs("chooseConfig", str6);
                    eGLConfig = null;
                    break;
                }
                EGLConfig eGLConfig2 = eGLConfigArr[i18];
                EGL10 egl104 = egl103;
                int i19 = i18;
                int i26 = i17;
                String str7 = str6;
                int iA = cVar.a(egl104, eGLDisplay, eGLConfig2, 12325, 0);
                str3 = str5;
                int iA2 = cVar.a(egl104, eGLDisplay, eGLConfig2, 12326, 0);
                if (iA >= cVar.f417965h && iA2 >= cVar.f417966i) {
                    EGL10 egl105 = egl103;
                    int iA3 = cVar.a(egl105, eGLDisplay, eGLConfig2, 12324, 0);
                    int iA4 = cVar.a(egl105, eGLDisplay, eGLConfig2, 12323, 0);
                    int iA5 = cVar.a(egl105, eGLDisplay, eGLConfig2, 12322, 0);
                    egl10 = egl103;
                    int iA6 = cVar.a(egl105, eGLDisplay, eGLConfig2, 12321, 0);
                    if (iA3 == cVar.f417961d && iA4 == cVar.f417962e && iA5 == cVar.f417963f && iA6 == cVar.f417964g) {
                        SnsMethodCalculate.markEndTimeMs("chooseConfig", str7);
                        eGLConfig = eGLConfig2;
                        break;
                    }
                } else {
                    egl10 = egl103;
                }
                i18 = i19 + 1;
                str6 = str7;
                i17 = i26;
                egl103 = egl10;
                str5 = str3;
            }
            if (eGLConfig == null) {
                IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("No config chosen");
                SnsMethodCalculate.markEndTimeMs("chooseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
                throw illegalArgumentException4;
            }
            SnsMethodCalculate.markEndTimeMs("chooseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$BaseConfigChooser");
            this.f417992e = eGLConfig;
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            g gVar = gLTextureView.f156174i;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            EGL10 egl106 = this.f417989b;
            EGLDisplay eGLDisplay2 = this.f417990c;
            EGLConfig eGLConfig3 = this.f417992e;
            d dVar = (d) gVar;
            dVar.getClass();
            str4 = str3;
            SnsMethodCalculate.markStartTimeMs(str4, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$DefaultContextFactory");
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            GLTextureView gLTextureView2 = dVar.f417968a;
            int i27 = gLTextureView2.f156177o;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            int[] iArr2 = {12440, i27, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            int i28 = gLTextureView2.f156177o;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            if (i28 == 0) {
                iArr2 = null;
            }
            EGLContext eGLContextEglCreateContext = egl106.eglCreateContext(eGLDisplay2, eGLConfig3, eGLContext, iArr2);
            SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$DefaultContextFactory");
            this.f417993f = eGLContextEglCreateContext;
        }
        EGLContext eGLContext2 = this.f417993f;
        if (eGLContext2 != null && eGLContext2 != EGL10.EGL_NO_CONTEXT) {
            this.f417991d = null;
            SnsMethodCalculate.markEndTimeMs(str, str2);
            return;
        }
        String str8 = str2;
        this.f417993f = null;
        SnsMethodCalculate.markStartTimeMs("throwEglException", str8);
        int iEglGetError = this.f417989b.eglGetError();
        SnsMethodCalculate.markStartTimeMs("throwEglException", str8);
        RuntimeException runtimeException3 = new RuntimeException(d(str4, iEglGetError));
        SnsMethodCalculate.markEndTimeMs("throwEglException", str8);
        throw runtimeException3;
    }
}
