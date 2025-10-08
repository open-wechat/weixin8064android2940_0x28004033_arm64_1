package m31;

import android.content.Context;
import android.opengl.EGLContext;
import android.view.SurfaceHolder;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class p extends ng.j implements u {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f302170p = 0;

    /* renamed from: g, reason: collision with root package name */
    public n f302171g;

    /* renamed from: h, reason: collision with root package name */
    public SurfaceHolder f302172h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f302173i;

    /* renamed from: m, reason: collision with root package name */
    public int f302174m;

    /* renamed from: n, reason: collision with root package name */
    public int f302175n;

    /* renamed from: o, reason: collision with root package name */
    public int f302176o;

    public p(Context context) {
        super(context);
        this.f302172h = null;
        this.f302173i = false;
        this.f302174m = 0;
        this.f302175n = 0;
        this.f302176o = 0;
        a aVar = new a(this);
        this.f302171g = aVar;
        aVar.init();
    }

    public void b(o oVar) {
        if (oVar != null) {
            post(new i(this, oVar));
        }
    }

    public Object c() {
        return super.getSurfaceTexture();
    }

    @Override // ng.j, ng.r
    public void d(boolean z16, int i16, di5.l lVar, MBRuntime mBRuntime) {
        post(new m(this, i16, z16, lVar, mBRuntime));
    }

    public void f(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        super.surfaceChanged(surfaceHolder, i16, i17, i18);
    }

    @Override // m31.u
    public pm0.c getAbsSurfaceRenderer() {
        return this.f302171g.getAbsSurfaceRenderer();
    }

    @Override // m31.u
    public EGLContext getEGLContext() {
        return this.f302171g.getEGLContext();
    }

    @Override // m31.u
    public int getPreviewTextureId() {
        return this.f302171g.getPreviewTextureId();
    }

    @Override // m31.u
    public int getSurfaceHeight() {
        return this.f302175n;
    }

    @Override // ng.j
    public Object getSurfaceTexture() {
        return this.f302171g.getSurfaceTexture();
    }

    @Override // m31.u
    public int getSurfaceWidth() {
        return this.f302174m;
    }

    public void h(SurfaceHolder surfaceHolder) {
        super.surfaceCreated(surfaceHolder);
    }

    public void i(SurfaceHolder surfaceHolder) {
        super.surfaceDestroyed(surfaceHolder);
    }

    @Override // m31.u
    public boolean isAvailable() {
        return this.f302173i;
    }

    @Override // hn0.r
    public void requestRender() {
        this.f302171g.requestRender();
    }

    @Override // m31.u
    public void setOnSurfaceTextureAvailableDelegate(t tVar) {
        m2.j("MicroMsg.GameGLSurfaceView", "setOnSurfaceTextureAvailableDelegate:", null);
        this.f302171g.setOnSurfaceTextureAvailableDelegate(tVar);
    }

    @Override // m31.u
    public void setOnTextureDrawFinishDelegate(di5.l lVar) {
        this.f302171g.setOnTextureDrawFinishDelegate(lVar);
    }

    @Override // m31.u
    public void setPreviewRenderer(pm0.c cVar) {
        this.f302171g.setPreviewRenderer(cVar);
    }

    @Override // ng.j, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        m2.j("MicroMsg.GameGLSurfaceView", "surfaceChanged %s", surfaceHolder);
        synchronized (this) {
            this.f302176o = i16;
            this.f302174m = i17;
            this.f302175n = i18;
            this.f302172h = surfaceHolder;
        }
        this.f302171g.x(surfaceHolder, i16, i17, i18, null);
    }

    @Override // ng.j, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        m2.j("MicroMsg.GameGLSurfaceView", "surfaceCreated %s", surfaceHolder);
        synchronized (this) {
            this.f302172h = surfaceHolder;
        }
        this.f302171g.g(surfaceHolder, null);
        synchronized (this) {
            this.f302173i = true;
        }
    }

    @Override // ng.j, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        m2.j("MicroMsg.GameGLSurfaceView", "surfaceDestroyed, holder:" + surfaceHolder, null);
        synchronized (this) {
            this.f302172h = surfaceHolder;
        }
        this.f302171g.e(surfaceHolder, null, false);
        synchronized (this) {
            this.f302173i = false;
        }
    }

    @Override // hn0.r
    public void t(di5.a aVar) {
        this.f302171g.t(aVar);
    }
}
