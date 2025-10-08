package m31;

import android.opengl.EGLContext;
import android.os.HandlerThread;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes13.dex */
public class f0 implements n {

    /* renamed from: d, reason: collision with root package name */
    public final p f302143d;

    /* renamed from: e, reason: collision with root package name */
    public HandlerThread f302144e;

    /* renamed from: f, reason: collision with root package name */
    public q3 f302145f;

    /* renamed from: g, reason: collision with root package name */
    public Surface f302146g;

    /* renamed from: h, reason: collision with root package name */
    public um0.h f302147h;

    /* renamed from: i, reason: collision with root package name */
    public pm0.c f302148i;

    /* renamed from: m, reason: collision with root package name */
    public in0.d f302149m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f302150n = new AtomicBoolean(false);

    /* renamed from: o, reason: collision with root package name */
    public pm0.c f302151o = null;

    /* renamed from: p, reason: collision with root package name */
    public volatile boolean f302152p = false;

    public f0(p pVar) {
        this.f302143d = pVar;
    }

    public void a(Runnable runnable) {
        if (Thread.currentThread().getId() == this.f302144e.getId()) {
            runnable.run();
        } else {
            this.f302145f.post(runnable);
        }
    }

    @Override // m31.n
    public void e(SurfaceHolder surfaceHolder, o oVar, boolean z16) {
        pm0.c cVar = this.f302151o;
        if (cVar != null) {
            cVar.n(false);
        }
        a(new b0(this, oVar));
    }

    @Override // m31.n
    public void g(SurfaceHolder surfaceHolder, o oVar) {
        try {
            this.f302151o = new x(this, 1, 2);
            setPreviewRenderer(new y(this, 1, 2));
            a(new z(this, surfaceHolder, oVar));
        } catch (Exception e16) {
            m2.e("MicroMsg.GameRecordableSurfaceView.RecordableImp", "hy: onSurfaceTextureAvailable, error:" + e16.getMessage(), null);
            this.f302143d.b(oVar);
        }
    }

    @Override // m31.u
    public pm0.c getAbsSurfaceRenderer() {
        return this.f302151o;
    }

    @Override // m31.u
    public EGLContext getEGLContext() {
        m2.j("MicroMsg.GameRecordableSurfaceView.RecordableImp", "getEGLContext environment:" + this.f302147h, null);
        um0.h hVar = this.f302147h;
        if (hVar == null) {
            return null;
        }
        return hVar.f374258c;
    }

    @Override // m31.u
    public int getPreviewTextureId() {
        m2.j("MicroMsg.GameRecordableSurfaceView.RecordableImp", "getPreviewTextureId previewController:" + this.f302149m.c(), null);
        in0.d dVar = this.f302149m;
        if (dVar == null || dVar.c() == null) {
            return -1;
        }
        return this.f302149m.c().f298746e;
    }

    @Override // m31.u
    public int getSurfaceHeight() {
        return this.f302143d.f302175n;
    }

    @Override // m31.n
    public Object getSurfaceTexture() {
        return this.f302149m.b();
    }

    @Override // m31.u
    public int getSurfaceWidth() {
        return this.f302143d.f302174m;
    }

    @Override // m31.n
    public void init() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("GameTextureView_renderThread", -2);
        this.f302144e = handlerThreadA;
        handlerThreadA.start();
        this.f302145f = new q3(this.f302144e.getLooper());
    }

    @Override // m31.u
    public boolean isAvailable() {
        return this.f302143d.f302173i;
    }

    @Override // m31.n
    public boolean j(int i16) {
        if (!this.f302152p) {
            return false;
        }
        int i17 = p.f302170p;
        if ((i16 & 1) > 0) {
            return !((i16 & 2) > 0);
        }
        return false;
    }

    @Override // hn0.r
    public void requestRender() {
        a(new d0(this));
    }

    @Override // m31.u
    public void setOnSurfaceTextureAvailableDelegate(t tVar) {
        if (this.f302150n.get()) {
            tVar.a(this.f302149m.b());
        }
    }

    @Override // m31.u
    public void setOnTextureDrawFinishDelegate(di5.l lVar) {
        m2.j("MicroMsg.GameRecordableSurfaceView.RecordableImp", "setOnTextureDrawFinishDelegate:", null);
        this.f302149m.f271219e = lVar;
    }

    @Override // m31.u
    public void setPreviewRenderer(pm0.c cVar) {
        m2.j("MicroMsg.GameRecordableSurfaceView.RecordableImp", "setRenderer: %d", Integer.valueOf(cVar.hashCode()));
        in0.d dVar = this.f302149m;
        if (dVar != null) {
            dVar.g(true, false);
            this.f302149m = new in0.h(this);
        }
        in0.h hVar = new in0.h(this);
        this.f302149m = hVar;
        hVar.i(cVar);
        a(new c0(this, cVar));
    }

    @Override // hn0.r
    public void t(di5.a aVar) {
        a(new e0(this, aVar));
    }

    @Override // m31.n
    public void x(SurfaceHolder surfaceHolder, int i16, int i17, int i18, o oVar) {
        a(new a0(this, i17, i18, surfaceHolder, i16, oVar));
    }
}
