package hn0;

import android.opengl.EGLContext;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class k implements q {

    /* renamed from: d, reason: collision with root package name */
    public um0.h f263399d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f263400e;

    /* renamed from: f, reason: collision with root package name */
    public HandlerThread f263401f;

    /* renamed from: g, reason: collision with root package name */
    public q3 f263402g;

    /* renamed from: h, reason: collision with root package name */
    public pm0.c f263403h;

    /* renamed from: i, reason: collision with root package name */
    public in0.d f263404i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f263405m;

    /* renamed from: n, reason: collision with root package name */
    public di5.l f263406n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f263407o = new ArrayList();

    public k() {
        a();
    }

    public final void a() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("CameraPreviewTextureView_renderThread", -2);
        handlerThreadA.start();
        this.f263402g = new q3(handlerThreadA.getLooper());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f263407o;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t((di5.a) it.next());
        }
        this.f263401f = handlerThreadA;
    }

    @Override // hn0.q
    public EGLContext getEGLContext() {
        um0.h hVar = this.f263399d;
        if (hVar != null) {
            return hVar.f374258c;
        }
        return null;
    }

    @Override // hn0.q
    public v63.o getFrameDataCallback() {
        in0.d dVar = this.f263404i;
        if (dVar != null) {
            return dVar.a();
        }
        return null;
    }

    @Override // hn0.q
    public lm0.c getPreviewTexture() {
        pm0.c cVar = this.f263403h;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    @Override // hn0.q
    public void l(di5.l lVar) {
        m2.o("MicroMsg.CameraPreviewGLTextureRender", "tryCameraPreview canPreview:" + this.f263405m, new Object[0]);
        if (!this.f263405m) {
            this.f263406n = lVar;
        } else if (lVar != null) {
            in0.d dVar = this.f263404i;
            lVar.invoke(dVar != null ? dVar.b() : null);
        }
    }

    @Override // hn0.q
    public void n() {
        m2.o("MicroMsg.CameraPreviewGLTextureRender", "tryStopCameraPreview", new Object[0]);
        this.f263406n = null;
    }

    @Override // hn0.q
    public void p(wm0.c cameraConfig) {
        kotlin.jvm.internal.o.g(cameraConfig, "cameraConfig");
        m2.j("MicroMsg.CameraPreviewGLTextureRender", "updateCameraConfig: " + cameraConfig, null);
        in0.d dVar = this.f263404i;
        if (dVar != null) {
            dVar.j(cameraConfig);
        }
    }

    @Override // hn0.q
    public void release() {
        t(new h(this));
    }

    @Override // hn0.r
    public void requestRender() {
        t(new i(this));
    }

    @Override // hn0.q
    public void setOnDrawListener(di5.l lVar) {
        in0.d dVar = this.f263404i;
        if (dVar != null) {
            dVar.f271219e = lVar;
        }
    }

    @Override // hn0.r
    public void t(final di5.a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        q3 q3Var = this.f263402g;
        if (q3Var == null) {
            this.f263407o.add(r16);
        } else if (q3Var != null) {
            q3Var.post(new Runnable(r16) { // from class: hn0.j

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f263398d;

                {
                    kotlin.jvm.internal.o.g(r16, "function");
                    this.f263398d = r16;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f263398d.invoke();
                }
            });
        }
    }

    @Override // hn0.q
    public void u(pm0.c renderer, boolean z16) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        m2.j("MicroMsg.CameraPreviewGLTextureRender", "setRenderer:" + renderer.hashCode() + "  cpuCrop:" + z16, null);
        in0.d dVar = this.f263404i;
        if (dVar != null) {
            in0.d.h(dVar, false, false, 3, null);
        }
        in0.d fVar = z16 ? new in0.f(this) : new in0.h(this);
        this.f263404i = fVar;
        fVar.i(renderer);
        this.f263403h = renderer;
    }

    @Override // hn0.q
    public void z() {
        pm0.c cVar;
        in0.d dVar = this.f263404i;
        if (dVar == null || (cVar = dVar.f271217c) == null) {
            return;
        }
        cVar.f328719k = true;
    }
}
