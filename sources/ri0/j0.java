package ri0;

import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class j0 implements hn0.q, m0 {

    /* renamed from: d */
    public final boolean f346173d;

    /* renamed from: e */
    public final oh5.g f346174e = oh5.h.a(x.f346267d);

    /* renamed from: f */
    public final oh5.g f346175f = oh5.h.a(w.f346250d);

    /* renamed from: g */
    public final HandlerThread f346176g;

    /* renamed from: h */
    public final q3 f346177h;

    /* renamed from: i */
    public um0.h f346178i;

    /* renamed from: m */
    public in0.d f346179m;

    /* renamed from: n */
    public EGLSurface f346180n;

    /* renamed from: o */
    public Object f346181o;

    /* renamed from: p */
    public j1 f346182p;

    /* renamed from: q */
    public vh0.i f346183q;

    /* renamed from: r */
    public di5.a f346184r;

    /* renamed from: s */
    public b f346185s;

    /* renamed from: t */
    public boolean f346186t;

    public j0(boolean z16, boolean z17) {
        this.f346173d = z17;
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("MicroMsg.LiveCoreRender", 10);
        this.f346176g = handlerThreadA;
        handlerThreadA.start();
        q3 q3Var = new q3(handlerThreadA.getLooper());
        this.f346177h = q3Var;
        q3Var.post(new f(this, z16));
    }

    @Override // ri0.m0
    public void b(Object obj, boolean z16) {
        t(new y(this, obj, z16));
    }

    public final vn.q1 c() {
        lm0.c cVarC;
        lm0.c cVarC2;
        in0.d dVar = this.f346179m;
        int i16 = 0;
        int i17 = (dVar == null || (cVarC2 = dVar.c()) == null) ? 0 : cVarC2.f298751m;
        in0.d dVar2 = this.f346179m;
        if (dVar2 != null && (cVarC = dVar2.c()) != null) {
            i16 = cVarC.f298752n;
        }
        return new vn.q1(i17, i16);
    }

    public final int d() {
        return ((Number) ((oh5.n) this.f346175f).getValue()).intValue();
    }

    public final int f() {
        return ((Number) ((oh5.n) this.f346174e).getValue()).intValue();
    }

    @Override // hn0.q
    public EGLContext getEGLContext() {
        um0.h hVar = this.f346178i;
        if (hVar != null) {
            return hVar.f374258c;
        }
        return null;
    }

    @Override // hn0.q
    public v63.o getFrameDataCallback() {
        in0.d dVar = this.f346179m;
        if (dVar != null) {
            return dVar.a();
        }
        return null;
    }

    @Override // hn0.q
    public lm0.c getPreviewTexture() {
        j1 j1Var = this.f346182p;
        if (j1Var != null) {
            return j1Var.g();
        }
        return null;
    }

    public j1 h(boolean z16, boolean z17, boolean z18) {
        return new j1(z16, z17, z18);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(di5.l r6) {
        /*
            r5 = this;
            ri0.j1 r0 = r5.f346182p
            if (r0 != 0) goto L5
            goto L3f
        L5:
            if (r6 != 0) goto L16
            com.tencent.mm.sdk.platformtools.e4 r1 = r0.P
            if (r1 == 0) goto Le
            r1.d()
        Le:
            com.tencent.mm.sdk.platformtools.e4 r1 = r0.P
            if (r1 == 0) goto L3d
            r1.quitSafely()
            goto L3d
        L16:
            com.tencent.mm.sdk.platformtools.e4 r1 = r0.P
            r2 = 1
            if (r1 == 0) goto L26
            boolean r1 = r1.isQuit()
            if (r1 != r2) goto L23
            r1 = r2
            goto L24
        L23:
            r1 = 0
        L24:
            if (r1 == 0) goto L34
        L26:
            com.tencent.mm.sdk.platformtools.e4 r1 = new com.tencent.mm.sdk.platformtools.e4
            ri0.i1 r3 = new ri0.i1
            r3.<init>(r0)
            java.lang.String r4 = "LiveRenderFpsCounter"
            r1.<init>(r4, r3, r2)
            r0.P = r1
        L34:
            com.tencent.mm.sdk.platformtools.e4 r1 = r0.P
            if (r1 == 0) goto L3d
            r2 = 1000(0x3e8, double:4.94E-321)
            r1.c(r2, r2)
        L3d:
            r0.N = r6
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ri0.j0.i(di5.l):void");
    }

    public final void k(int i16, int i17) {
        t(new e0(i16, i17, this));
    }

    @Override // hn0.q
    public void l(di5.l lVar) {
        in0.d dVar = this.f346179m;
        if ((dVar != null ? dVar.b() : null) == null) {
            this.f346184r = new b0(lVar, this);
            return;
        }
        if (lVar != null) {
            in0.d dVar2 = this.f346179m;
            lVar.invoke(dVar2 != null ? dVar2.b() : null);
        }
        StringBuilder sb6 = new StringBuilder("tryCameraPreview  ");
        in0.d dVar3 = this.f346179m;
        sb6.append(dVar3 != null ? dVar3.b() : null);
        m2.o("MicroMsg.LiveCoreRender", sb6.toString(), new Object[0]);
    }

    public final void m(b bVar) {
        this.f346185s = bVar;
        if (this.f346186t) {
            return;
        }
        t(new f0(this, bVar));
    }

    @Override // hn0.q
    public void n() {
    }

    @Override // hn0.q
    public void p(wm0.c cameraConfig) {
        kotlin.jvm.internal.o.g(cameraConfig, "cameraConfig");
        m2.o("MicroMsg.LiveCoreRender", "updateCameraConfig:" + cameraConfig, new Object[0]);
        in0.d dVar = this.f346179m;
        if (dVar != null) {
            dVar.j(cameraConfig);
        }
    }

    @Override // hn0.q
    public void release() {
        m2.j("MicroMsg.LiveCoreRender", "release live render manager", null);
        t(new s(this));
    }

    @Override // hn0.r
    public void requestRender() {
        t(new u(this));
    }

    @Override // hn0.q
    public void setOnDrawListener(di5.l lVar) {
        m2.o("MicroMsg.LiveCoreRender", "setOnDrawListener", new Object[0]);
        in0.d dVar = this.f346179m;
        if (dVar != null) {
            dVar.f271219e = lVar;
        }
    }

    @Override // hn0.r
    public void t(final di5.a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        this.f346177h.post(new Runnable(r16) { // from class: ri0.v

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f346247d;

            {
                kotlin.jvm.internal.o.g(r16, "function");
                this.f346247d = r16;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f346247d.invoke();
            }
        });
    }

    @Override // hn0.q
    public void u(pm0.c renderer, boolean z16) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        m2.o("MicroMsg.LiveCoreRender", "setPreviewRenderer cpuCrop:" + z16, new Object[0]);
        in0.d dVar = this.f346179m;
        if (dVar != null) {
            in0.d.h(dVar, false, false, 3, null);
        }
        in0.d fVar = z16 ? new in0.f(this) : new in0.h(this);
        this.f346179m = fVar;
        fVar.i(renderer);
        in0.d dVar2 = this.f346179m;
        if (dVar2 != null) {
            dVar2.f(null, null);
        }
        in0.d dVar3 = this.f346179m;
        if (dVar3 != null) {
            dVar3.f271215a.t(new in0.a(dVar3, new z(this), true, 0));
        }
    }

    @Override // hn0.q
    public void z() {
        pm0.c cVar;
        in0.d dVar = this.f346179m;
        if (dVar == null || (cVar = dVar.f271217c) == null) {
            return;
        }
        cVar.f328719k = true;
    }
}
