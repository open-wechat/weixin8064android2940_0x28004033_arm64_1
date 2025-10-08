package com.tencent.mm.plugin.voip.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import od4.g;
import od4.h;
import od4.i;
import od4.j;
import od4.k;
import od4.m;
import od4.n;
import od4.o;
import od4.q;
import od4.r;

/* loaded from: classes11.dex */
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener, View.OnLayoutChangeListener {

    /* renamed from: r */
    public static final n f166987r = new n(null);

    /* renamed from: d */
    public final WeakReference f166988d;

    /* renamed from: e */
    public m f166989e;

    /* renamed from: f */
    public q f166990f;

    /* renamed from: g */
    public boolean f166991g;

    /* renamed from: h */
    public i f166992h;

    /* renamed from: i */
    public j f166993i;

    /* renamed from: m */
    public k f166994m;

    /* renamed from: n */
    public int f166995n;

    /* renamed from: o */
    public int f166996o;

    /* renamed from: p */
    public boolean f166997p;

    /* renamed from: q */
    public final List f166998q;

    public GLTextureView(Context context) {
        super(context);
        this.f166988d = new WeakReference(this);
        this.f166998q = new ArrayList();
        setSurfaceTextureListener(this);
    }

    public final void a() {
        if (this.f166989e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public void b(Runnable runnable) {
        m mVar = this.f166989e;
        mVar.getClass();
        if (runnable == null) {
            throw new IllegalArgumentException("r must not be null");
        }
        n nVar = f166987r;
        synchronized (nVar) {
            mVar.f318834t.add(runnable);
            nVar.notifyAll();
        }
    }

    public void c(SurfaceTexture surfaceTexture, int i16, int i17, int i18) {
        m mVar = this.f166989e;
        mVar.getClass();
        n nVar = f166987r;
        synchronized (nVar) {
            mVar.f318829o = i17;
            mVar.f318830p = i18;
            mVar.f318835u = true;
            mVar.f318832r = true;
            mVar.f318833s = false;
            nVar.notifyAll();
            while (!mVar.f318822e && !mVar.f318833s) {
                if (!(mVar.f318826i && mVar.f318827m && mVar.b())) {
                    break;
                }
                mVar.getId();
                try {
                    f166987r.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void d(SurfaceTexture surfaceTexture) {
        m mVar = this.f166989e;
        mVar.getClass();
        n nVar = f166987r;
        synchronized (nVar) {
            mVar.getId();
            mVar.f318823f = true;
            nVar.notifyAll();
            while (mVar.f318825h && !mVar.f318822e) {
                try {
                    f166987r.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void e(SurfaceTexture surfaceTexture) {
        m mVar = this.f166989e;
        mVar.getClass();
        n nVar = f166987r;
        synchronized (nVar) {
            mVar.getId();
            mVar.f318823f = false;
            nVar.notifyAll();
            while (!mVar.f318825h && !mVar.f318822e) {
                try {
                    f166987r.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void finalize() throws Throwable {
        try {
            m mVar = this.f166989e;
            if (mVar != null) {
                mVar.c();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f166995n;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f166997p;
    }

    public int getRenderMode() {
        int i16;
        m mVar = this.f166989e;
        mVar.getClass();
        synchronized (f166987r) {
            i16 = mVar.f318831q;
        }
        return i16;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        int i16;
        super.onAttachedToWindow();
        if (this.f166991g && this.f166990f != null) {
            m mVar = this.f166989e;
            if (mVar != null) {
                synchronized (f166987r) {
                    i16 = mVar.f318831q;
                }
            } else {
                i16 = 1;
            }
            m mVar2 = new m(this.f166988d);
            this.f166989e = mVar2;
            if (i16 != 1) {
                if (i16 < 0 || i16 > 1) {
                    throw new IllegalArgumentException("renderMode");
                }
                n nVar = f166987r;
                synchronized (nVar) {
                    mVar2.f318831q = i16;
                    nVar.notifyAll();
                }
            }
            this.f166989e.start();
        }
        this.f166991g = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        e(getSurfaceTexture());
        m mVar = this.f166989e;
        if (mVar != null) {
            mVar.c();
        }
        this.f166991g = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        c(getSurfaceTexture(), 0, i18 - i16, i19 - i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        d(surfaceTexture);
        c(surfaceTexture, 0, i16, i17);
        Iterator it = ((ArrayList) this.f166998q).iterator();
        while (it.hasNext()) {
            ((TextureView.SurfaceTextureListener) it.next()).onSurfaceTextureAvailable(surfaceTexture, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Iterator it = this.f166998q.iterator();
        while (it.hasNext()) {
            ((TextureView.SurfaceTextureListener) it.next()).onSurfaceTextureDestroyed(surfaceTexture);
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        c(surfaceTexture, 0, i16, i17);
        Iterator it = ((ArrayList) this.f166998q).iterator();
        while (it.hasNext()) {
            ((TextureView.SurfaceTextureListener) it.next()).onSurfaceTextureSizeChanged(surfaceTexture, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Iterator it = this.f166998q.iterator();
        while (it.hasNext()) {
            ((TextureView.SurfaceTextureListener) it.next()).onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    public void setDebugFlags(int i16) {
        this.f166995n = i16;
    }

    public void setEGLConfigChooser(i iVar) {
        a();
        this.f166992h = iVar;
    }

    public void setEGLContextClientVersion(int i16) {
        a();
        this.f166996o = i16;
    }

    public void setEGLContextFactory(j jVar) {
        a();
        this.f166993i = jVar;
    }

    public void setEGLWindowSurfaceFactory(k kVar) {
        a();
        this.f166994m = kVar;
    }

    public void setGLWrapper(o oVar) {
    }

    public void setPreserveEGLContextOnPause(boolean z16) {
        this.f166997p = z16;
    }

    public void setRenderMode(int i16) {
        m mVar = this.f166989e;
        mVar.getClass();
        if (i16 < 0 || i16 > 1) {
            throw new IllegalArgumentException("renderMode");
        }
        n nVar = f166987r;
        synchronized (nVar) {
            mVar.f318831q = i16;
            nVar.notifyAll();
        }
    }

    public void setRenderer(q qVar) {
        a();
        if (this.f166992h == null) {
            this.f166992h = new r(this, true);
        }
        if (this.f166993i == null) {
            this.f166993i = new g(this, null);
        }
        if (this.f166994m == null) {
            this.f166994m = new h(null);
        }
        this.f166990f = qVar;
        m mVar = new m(this.f166988d);
        this.f166989e = mVar;
        mVar.start();
    }

    public void setEGLConfigChooser(boolean z16) {
        setEGLConfigChooser(new r(this, z16));
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f166988d = new WeakReference(this);
        this.f166998q = new ArrayList();
        setSurfaceTextureListener(this);
    }
}
