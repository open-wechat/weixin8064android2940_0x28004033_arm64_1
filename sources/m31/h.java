package m31;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes13.dex */
public abstract class h extends ng.k implements u {

    /* renamed from: g, reason: collision with root package name */
    public SurfaceTexture f302154g;

    /* renamed from: h, reason: collision with root package name */
    public um0.h f302155h;

    /* renamed from: i, reason: collision with root package name */
    public HandlerThread f302156i;

    /* renamed from: m, reason: collision with root package name */
    public q3 f302157m;

    /* renamed from: n, reason: collision with root package name */
    public pm0.c f302158n;

    /* renamed from: o, reason: collision with root package name */
    public in0.d f302159o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f302160p;

    public h(Context context) {
        super(context);
        this.f302160p = new AtomicBoolean(false);
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("GameTextureView_renderThread", -2);
        this.f302156i = handlerThreadA;
        handlerThreadA.start();
        this.f302157m = new q3(this.f302156i.getLooper());
    }

    public static /* synthetic */ boolean a(h hVar, SurfaceTexture surfaceTexture) {
        super.onSurfaceTextureDestroyed(surfaceTexture);
        return false;
    }

    public void f(Runnable runnable) {
        if (Thread.currentThread().getId() == this.f302156i.getId()) {
            runnable.run();
        } else {
            this.f302157m.post(runnable);
        }
    }

    @Override // m31.u
    public abstract /* synthetic */ pm0.c getAbsSurfaceRenderer();

    @Override // m31.u
    public EGLContext getEGLContext() {
        um0.h hVar = this.f302155h;
        if (hVar == null) {
            return null;
        }
        return hVar.f374258c;
    }

    @Override // m31.u
    public int getPreviewTextureId() {
        in0.d dVar = this.f302159o;
        if (dVar == null || dVar.c() == null) {
            return -1;
        }
        return this.f302159o.c().f298746e;
    }

    @Override // m31.u
    public abstract /* synthetic */ int getSurfaceHeight();

    @Override // m31.u
    public abstract /* synthetic */ int getSurfaceWidth();

    @Override // ng.k, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.CameraPreviewGLTextureView", "onSurfaceTextureAvailable, surfaceTexture:%s, width:%d, height:%d", surfaceTexture, Integer.valueOf(i16), Integer.valueOf(i17));
        f(new c(this, i16, i17, surfaceTexture));
    }

    @Override // ng.k, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m2.j("MicroMsg.CameraPreviewGLTextureView", "onSurfaceTextureDestroyed", null);
        f(new g(this));
        return false;
    }

    @Override // ng.k, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.CameraPreviewGLTextureView", "onSurfaceTextureSizeChanged, surfaceTexture:%s, width:%d, height:%d", surfaceTexture, Integer.valueOf(i16), Integer.valueOf(i17));
        f(new d(this, i16, i17));
    }

    @Override // hn0.r
    public void requestRender() {
        f(new f(this));
    }

    @Override // m31.u
    public void setOnSurfaceTextureAvailableDelegate(t tVar) {
        if (this.f302160p.get()) {
            tVar.a(this.f302159o.b());
        }
    }

    @Override // m31.u
    public void setOnTextureDrawFinishDelegate(di5.l lVar) {
        this.f302159o.f271219e = lVar;
    }

    @Override // m31.u
    public void setPreviewRenderer(pm0.c cVar) {
        m2.j("MicroMsg.CameraPreviewGLTextureView", "setRenderer: %d", Integer.valueOf(cVar.hashCode()));
        in0.d dVar = this.f302159o;
        if (dVar != null) {
            dVar.g(true, false);
            this.f302159o = new in0.h(this);
        }
        in0.h hVar = new in0.h(this);
        this.f302159o = hVar;
        hVar.i(cVar);
        f(new e(this, cVar));
    }

    @Override // hn0.r
    public void t(di5.a aVar) {
        if (Thread.currentThread().getId() == this.f302156i.getId()) {
            aVar.invoke();
        } else {
            this.f302157m.post(new b(this, aVar));
        }
    }
}
