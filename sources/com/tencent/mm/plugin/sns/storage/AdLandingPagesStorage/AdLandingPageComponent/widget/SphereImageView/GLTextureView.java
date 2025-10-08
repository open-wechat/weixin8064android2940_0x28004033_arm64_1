package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wx3.d;
import wx3.e;
import wx3.f;
import wx3.g;
import wx3.h;
import wx3.j;
import wx3.k;
import wx3.l;
import wx3.n;
import wx3.o;

/* loaded from: classes13.dex */
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener, View.OnLayoutChangeListener {

    /* renamed from: r, reason: collision with root package name */
    public static final k f156168r = new k(null);

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f156169d;

    /* renamed from: e, reason: collision with root package name */
    public j f156170e;

    /* renamed from: f, reason: collision with root package name */
    public n f156171f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f156172g;

    /* renamed from: h, reason: collision with root package name */
    public f f156173h;

    /* renamed from: i, reason: collision with root package name */
    public g f156174i;

    /* renamed from: m, reason: collision with root package name */
    public h f156175m;

    /* renamed from: n, reason: collision with root package name */
    public int f156176n;

    /* renamed from: o, reason: collision with root package name */
    public int f156177o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f156178p;

    /* renamed from: q, reason: collision with root package name */
    public final List f156179q;

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156169d = new WeakReference(this);
        this.f156179q = new ArrayList();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        setSurfaceTextureListener(this);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public static /* synthetic */ k a() {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        k kVar = f156168r;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        return kVar;
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("checkRenderThreadState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        if (this.f156170e == null) {
            SnsMethodCalculate.markEndTimeMs("checkRenderThreadState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        } else {
            IllegalStateException illegalStateException = new IllegalStateException("setRenderer has already been called for this instance.");
            SnsMethodCalculate.markEndTimeMs("checkRenderThreadState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
            throw illegalStateException;
        }
    }

    public void c(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("queueEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        j jVar = this.f156170e;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("queueEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        if (runnable == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("r must not be null");
            SnsMethodCalculate.markEndTimeMs("queueEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
            throw illegalArgumentException;
        }
        a();
        k kVar = f156168r;
        synchronized (kVar) {
            try {
                jVar.f418008t.add(runnable);
                a();
                kVar.notifyAll();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("queueEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("queueEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        SnsMethodCalculate.markEndTimeMs("queueEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("requestRender", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        j jVar = this.f156170e;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("requestRender", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        a();
        k kVar = f156168r;
        synchronized (kVar) {
            try {
                jVar.f418006r = true;
                a();
                kVar.notifyAll();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("requestRender", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("requestRender", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        SnsMethodCalculate.markEndTimeMs("requestRender", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void e(SurfaceTexture surfaceTexture, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("surfaceChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        j jVar = this.f156170e;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onWindowResize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        a();
        k kVar = f156168r;
        synchronized (kVar) {
            try {
                jVar.f418003o = i17;
                jVar.f418004p = i18;
                jVar.f418009u = true;
                jVar.f418006r = true;
                jVar.f418007s = false;
                a();
                kVar.notifyAll();
                while (!jVar.f417996e && !jVar.f418007s) {
                    SnsMethodCalculate.markStartTimeMs("ableToDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                    boolean z16 = jVar.f418000i && jVar.f418001m && jVar.c();
                    SnsMethodCalculate.markEndTimeMs("ableToDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                    if (!z16) {
                        break;
                    }
                    try {
                        a();
                        f156168r.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("onWindowResize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onWindowResize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        SnsMethodCalculate.markEndTimeMs("surfaceChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void finalize() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("finalize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        try {
            j jVar = this.f156170e;
            if (jVar != null) {
                jVar.d();
            }
        } finally {
            super.finalize();
            SnsMethodCalculate.markEndTimeMs("finalize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        }
    }

    public int getDebugFlags() {
        SnsMethodCalculate.markStartTimeMs("getDebugFlags", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        int i16 = this.f156176n;
        SnsMethodCalculate.markEndTimeMs("getDebugFlags", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        return i16;
    }

    public boolean getPreserveEGLContextOnPause() {
        SnsMethodCalculate.markStartTimeMs("getPreserveEGLContextOnPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        boolean z16 = this.f156178p;
        SnsMethodCalculate.markEndTimeMs("getPreserveEGLContextOnPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        return z16;
    }

    public int getRenderMode() {
        SnsMethodCalculate.markStartTimeMs("getRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        int iA = this.f156170e.a();
        SnsMethodCalculate.markEndTimeMs("getRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        return iA;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        super.onAttachedToWindow();
        if (this.f156172g && this.f156171f != null) {
            j jVar = this.f156170e;
            int iA = jVar != null ? jVar.a() : 1;
            j jVar2 = new j(this.f156169d);
            this.f156170e = jVar2;
            if (iA != 1) {
                jVar2.e(iA);
            }
            this.f156170e.start();
        }
        this.f156172g = false;
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        j jVar = this.f156170e;
        if (jVar != null) {
            jVar.d();
        }
        this.f156172g = true;
        super.onDetachedFromWindow();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        e(getSurfaceTexture(), 0, i18 - i16, i19 - i17);
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        SnsMethodCalculate.markStartTimeMs("surfaceCreated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        j jVar = this.f156170e;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("surfaceCreated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        a();
        k kVar = f156168r;
        synchronized (kVar) {
            try {
                jVar.f417997f = true;
                a();
                kVar.notifyAll();
                while (jVar.f417999h && !jVar.f417996e) {
                    try {
                        a();
                        f156168r.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("surfaceCreated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("surfaceCreated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        SnsMethodCalculate.markEndTimeMs("surfaceCreated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        e(surfaceTexture, 0, i16, i17);
        Iterator it = ((ArrayList) this.f156179q).iterator();
        while (it.hasNext()) {
            ((TextureView.SurfaceTextureListener) it.next()).onSurfaceTextureAvailable(surfaceTexture, i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        SnsMethodCalculate.markStartTimeMs("surfaceDestroyed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        j jVar = this.f156170e;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("surfaceDestroyed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        a();
        k kVar = f156168r;
        synchronized (kVar) {
            try {
                jVar.f417997f = false;
                a();
                kVar.notifyAll();
                while (!jVar.f417999h && !jVar.f417996e) {
                    try {
                        a();
                        f156168r.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("surfaceDestroyed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("surfaceDestroyed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$GLThread");
        SnsMethodCalculate.markEndTimeMs("surfaceDestroyed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        Iterator it = ((ArrayList) this.f156179q).iterator();
        while (it.hasNext()) {
            ((TextureView.SurfaceTextureListener) it.next()).onSurfaceTextureDestroyed(surfaceTexture);
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureSizeChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        e(surfaceTexture, 0, i16, i17);
        Iterator it = ((ArrayList) this.f156179q).iterator();
        while (it.hasNext()) {
            ((TextureView.SurfaceTextureListener) it.next()).onSurfaceTextureSizeChanged(surfaceTexture, i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureSizeChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        Iterator it = ((ArrayList) this.f156179q).iterator();
        while (it.hasNext()) {
            ((TextureView.SurfaceTextureListener) it.next()).onSurfaceTextureUpdated(surfaceTexture);
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setDebugFlags(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDebugFlags", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        this.f156176n = i16;
        SnsMethodCalculate.markEndTimeMs("setDebugFlags", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setEGLConfigChooser(f fVar) {
        SnsMethodCalculate.markStartTimeMs("setEGLConfigChooser", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        b();
        this.f156173h = fVar;
        SnsMethodCalculate.markEndTimeMs("setEGLConfigChooser", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setEGLContextClientVersion(int i16) {
        SnsMethodCalculate.markStartTimeMs("setEGLContextClientVersion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        b();
        this.f156177o = i16;
        SnsMethodCalculate.markEndTimeMs("setEGLContextClientVersion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setEGLContextFactory(g gVar) {
        SnsMethodCalculate.markStartTimeMs("setEGLContextFactory", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        b();
        this.f156174i = gVar;
        SnsMethodCalculate.markEndTimeMs("setEGLContextFactory", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setEGLWindowSurfaceFactory(h hVar) {
        SnsMethodCalculate.markStartTimeMs("setEGLWindowSurfaceFactory", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        b();
        this.f156175m = hVar;
        SnsMethodCalculate.markEndTimeMs("setEGLWindowSurfaceFactory", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setGLWrapper(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setGLWrapper", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        SnsMethodCalculate.markEndTimeMs("setGLWrapper", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setPreserveEGLContextOnPause(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPreserveEGLContextOnPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        this.f156178p = z16;
        SnsMethodCalculate.markEndTimeMs("setPreserveEGLContextOnPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setRenderMode(int i16) {
        SnsMethodCalculate.markStartTimeMs("setRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        this.f156170e.e(i16);
        SnsMethodCalculate.markEndTimeMs("setRenderMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setRenderer(n nVar) {
        SnsMethodCalculate.markStartTimeMs("setRenderer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        b();
        if (this.f156173h == null) {
            this.f156173h = new o(this, true);
        }
        if (this.f156174i == null) {
            this.f156174i = new d(this, null);
        }
        if (this.f156175m == null) {
            this.f156175m = new e(null);
        }
        this.f156171f = nVar;
        j jVar = new j(this.f156169d);
        this.f156170e = jVar;
        jVar.start();
        SnsMethodCalculate.markEndTimeMs("setRenderer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }

    public void setEGLConfigChooser(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEGLConfigChooser", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
        setEGLConfigChooser(new o(this, z16));
        SnsMethodCalculate.markEndTimeMs("setEGLConfigChooser", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView");
    }
}
