package wx3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes13.dex */
public class j extends Thread {

    /* renamed from: x */
    public static final /* synthetic */ int f417994x = 0;

    /* renamed from: d */
    public boolean f417995d;

    /* renamed from: e */
    public boolean f417996e;

    /* renamed from: f */
    public boolean f417997f;

    /* renamed from: g */
    public boolean f417998g;

    /* renamed from: h */
    public boolean f417999h;

    /* renamed from: i */
    public boolean f418000i;

    /* renamed from: m */
    public boolean f418001m;

    /* renamed from: n */
    public boolean f418002n;

    /* renamed from: s */
    public boolean f418007s;

    /* renamed from: v */
    public i f418010v;

    /* renamed from: w */
    public final WeakReference f418011w;

    /* renamed from: t */
    public final ArrayList f418008t = new ArrayList();

    /* renamed from: u */
    public boolean f418009u = true;

    /* renamed from: o */
    public int f418003o = 0;

    /* renamed from: p */
    public int f418004p = 0;

    /* renamed from: r */
    public boolean f418006r = true;

    /* renamed from: q */
    public int f418005q = 1;

    public j(WeakReference weakReference) {
        this.f418011w = weakReference;
    }

    public int a() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("getRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        GLTextureView.a();
        synchronized (GLTextureView.f156168r) {
            try {
                i16 = this.f418005q;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("getRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:293:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wx3.j.b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() {
        /*
            r4 = this;
            java.lang.String r0 = "readyToDraw"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r4.f417997f
            if (r2 == 0) goto L22
            boolean r2 = r4.f417998g
            if (r2 != 0) goto L22
            int r2 = r4.f418003o
            if (r2 <= 0) goto L22
            int r2 = r4.f418004p
            if (r2 <= 0) goto L22
            boolean r2 = r4.f418006r
            r3 = 1
            if (r2 != 0) goto L23
            int r2 = r4.f418005q
            if (r2 != r3) goto L22
            goto L23
        L22:
            r3 = 0
        L23:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wx3.j.c():boolean");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("requestExitAndWait", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        GLTextureView.a();
        k kVar = GLTextureView.f156168r;
        synchronized (kVar) {
            try {
                this.f417995d = true;
                GLTextureView.a();
                kVar.notifyAll();
                while (!this.f417996e) {
                    try {
                        GLTextureView.a();
                        GLTextureView.f156168r.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("requestExitAndWait", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("requestExitAndWait", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
    }

    public void e(int i16) {
        SnsMethodCalculate.markStartTimeMs("setRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        if (i16 < 0 || i16 > 1) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("renderMode");
            SnsMethodCalculate.markEndTimeMs("setRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
            throw illegalArgumentException;
        }
        GLTextureView.a();
        k kVar = GLTextureView.f156168r;
        synchronized (kVar) {
            try {
                this.f418005q = i16;
                GLTextureView.a();
                kVar.notifyAll();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("setRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("stopEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        if (this.f418000i) {
            i iVar = this.f418010v;
            iVar.getClass();
            SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            if (iVar.f417993f != null) {
                GLTextureView gLTextureView = (GLTextureView) iVar.f417988a.get();
                if (gLTextureView != null) {
                    k kVar = GLTextureView.f156168r;
                    SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                    g gVar = gLTextureView.f156174i;
                    SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
                    EGL10 egl10 = iVar.f417989b;
                    EGLDisplay eGLDisplay = iVar.f417990c;
                    EGLContext eGLContext = iVar.f417993f;
                    ((d) gVar).getClass();
                    SnsMethodCalculate.markStartTimeMs("destroyContext", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$DefaultContextFactory");
                    if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                        Objects.toString(eGLDisplay);
                        Objects.toString(eGLContext);
                        int iEglGetError = egl10.eglGetError();
                        SnsMethodCalculate.markStartTimeMs("throwEglException", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
                        RuntimeException runtimeException = new RuntimeException(i.d("eglDestroyContex", iEglGetError));
                        SnsMethodCalculate.markEndTimeMs("throwEglException", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
                        throw runtimeException;
                    }
                    SnsMethodCalculate.markEndTimeMs("destroyContext", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$DefaultContextFactory");
                }
                iVar.f417993f = null;
            }
            EGLDisplay eGLDisplay2 = iVar.f417990c;
            if (eGLDisplay2 != null) {
                iVar.f417989b.eglTerminate(eGLDisplay2);
                iVar.f417990c = null;
            }
            SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            this.f418000i = false;
            GLTextureView.a();
            k kVar2 = GLTextureView.f156168r;
            SnsMethodCalculate.markStartTimeMs("releaseEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
            if (kVar2.f418015d == this) {
                kVar2.f418015d = null;
            }
            kVar2.notifyAll();
            SnsMethodCalculate.markEndTimeMs("releaseEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThreadManager");
        }
        SnsMethodCalculate.markEndTimeMs("stopEglContextLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("stopEglSurfaceLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        if (this.f418001m) {
            this.f418001m = false;
            i iVar = this.f418010v;
            iVar.getClass();
            SnsMethodCalculate.markStartTimeMs("destroySurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
            iVar.c();
            SnsMethodCalculate.markEndTimeMs("destroySurface", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$EglHelper");
        }
        SnsMethodCalculate.markEndTimeMs("stopEglSurfaceLocked", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        setName("GLThread " + getId());
        try {
            b();
        } catch (InterruptedException unused) {
        } catch (Throwable th6) {
            GLTextureView.a();
            GLTextureView.f156168r.c(this);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
            throw th6;
        }
        GLTextureView.a();
        GLTextureView.f156168r.c(this);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
    }
}
