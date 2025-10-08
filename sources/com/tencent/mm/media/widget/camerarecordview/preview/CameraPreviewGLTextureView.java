package com.tencent.mm.media.widget.camerarecordview.preview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import di5.a;
import di5.l;
import hn0.m;
import hn0.n;
import hn0.q;
import in0.d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import pm0.c;
import um0.h;
import v63.o;
import wd5.f;
import wd5.i;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\b\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dB\u001d\b\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001c\u0010\u001eJ\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J \u0010\n\u001a\u00020\b2\u0016\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/media/widget/camerarecordview/preview/CameraPreviewGLTextureView;", "Lcom/tencent/mm/media/widget/camerarecordview/preview/CameraObservableTextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lhn0/q;", "Landroid/opengl/EGLContext;", "getEGLContext", "Lkotlin/Function1;", "Llm0/c;", "Loh5/f0;", "frameDrawCallback", "setOnDrawListener", "getPreviewTexture", "Lv63/o;", "getFrameDataCallback", "Lpm0/c;", "s", "Lpm0/c;", "getRenderer", "()Lpm0/c;", "setRenderer", "(Lpm0/c;)V", "renderer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "camera-widget-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class CameraPreviewGLTextureView extends CameraObservableTextureView implements q {

    /* renamed from: i, reason: collision with root package name */
    public h f64933i;

    /* renamed from: m, reason: collision with root package name */
    public SurfaceTexture f64934m;

    /* renamed from: n, reason: collision with root package name */
    public Surface f64935n;

    /* renamed from: o, reason: collision with root package name */
    public int f64936o;

    /* renamed from: p, reason: collision with root package name */
    public int f64937p;

    /* renamed from: q, reason: collision with root package name */
    public HandlerThread f64938q;

    /* renamed from: r, reason: collision with root package name */
    public q3 f64939r;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public c renderer;

    /* renamed from: t, reason: collision with root package name */
    public d f64941t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f64942u;

    /* renamed from: v, reason: collision with root package name */
    public l f64943v;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f64944w;

    public CameraPreviewGLTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f64944w = new ArrayList();
        setSurfaceTextureListener(this);
        F();
    }

    public final void F() {
        int i16 = i.f391268b;
        HandlerThread handlerThreadA = f.a("CameraPreviewTextureView_renderThread", -2);
        handlerThreadA.start();
        this.f64939r = new q3(handlerThreadA.getLooper());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f64944w;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t((a) it.next());
        }
        this.f64938q = handlerThreadA;
    }

    @Override // hn0.q
    public EGLContext getEGLContext() {
        h hVar = this.f64933i;
        if (hVar != null) {
            return hVar.f374258c;
        }
        return null;
    }

    @Override // hn0.q
    public o getFrameDataCallback() {
        d dVar = this.f64941t;
        if (dVar != null) {
            return dVar.a();
        }
        return null;
    }

    @Override // hn0.q
    public lm0.c getPreviewTexture() {
        c cVar = this.renderer;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public final c getRenderer() {
        return this.renderer;
    }

    @Override // hn0.q
    public void l(l lVar) {
        m2.o("MicroMsg.CameraPreviewGLTextureView", "tryCameraPreview canPreview:" + this.f64942u, new Object[0]);
        if (!this.f64942u) {
            this.f64943v = lVar;
        } else if (lVar != null) {
            d dVar = this.f64941t;
            lVar.invoke(dVar != null ? dVar.b() : null);
        }
    }

    @Override // hn0.q
    public void n() {
        m2.o("MicroMsg.CameraPreviewGLTextureView", "tryStopCameraPreview", new Object[0]);
        this.f64943v = null;
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraObservableTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.CameraPreviewGLTextureView", "onSurfaceTextureAvailable, surfaceTexture:" + surfaceTexture + ", width:" + i16 + ", height:" + i17 + ", handler: " + this.f64939r, null);
        if (this.f64939r == null) {
            F();
        }
        t(new hn0.l(this, surfaceTexture, i16, i17, surfaceTexture));
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraObservableTextureView, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        super.onSurfaceTextureDestroyed(p06);
        m2.j("MicroMsg.CameraPreviewGLTextureView", "onSurfaceTextureDestroyed", null);
        this.f64942u = false;
        t(new m(this));
        return false;
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraObservableTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.CameraPreviewGLTextureView", "onSurfaceTextureSizeChanged, surfaceTexture:" + surfaceTexture + ", width:" + i16 + ", height:" + i17, null);
        t(new n(this, i16, i17));
    }

    @Override // hn0.q
    public void p(wm0.c cameraConfig) {
        kotlin.jvm.internal.o.g(cameraConfig, "cameraConfig");
        m2.j("MicroMsg.CameraPreviewGLTextureView", "updateCameraConfig: " + cameraConfig, null);
        d dVar = this.f64941t;
        if (dVar != null) {
            dVar.j(cameraConfig);
        }
    }

    @Override // hn0.q
    public void release() {
        c cVar = this.renderer;
        if (cVar != null) {
            c.o(cVar, false, 1, null);
        }
        this.renderer = null;
        setSurfaceTextureListener(null);
        d dVar = this.f64941t;
        if (dVar != null) {
            d.h(dVar, false, false, 3, null);
        }
    }

    @Override // hn0.r
    public void requestRender() {
        t(new hn0.o(this));
    }

    @Override // hn0.q
    public void setOnDrawListener(l lVar) {
        d dVar = this.f64941t;
        if (dVar != null) {
            dVar.f271219e = lVar;
        }
    }

    public final void setRenderer(c cVar) {
        this.renderer = cVar;
    }

    @Override // hn0.r
    public void t(final a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        q3 q3Var = this.f64939r;
        if (q3Var == null) {
            this.f64944w.add(r16);
        } else if (q3Var != null) {
            q3Var.post(new Runnable(r16) { // from class: hn0.p

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f263418d;

                {
                    kotlin.jvm.internal.o.g(r16, "function");
                    this.f263418d = r16;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f263418d.invoke();
                }
            });
        }
    }

    @Override // hn0.q
    public void u(c renderer, boolean z16) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        m2.j("MicroMsg.CameraPreviewGLTextureView", "setRenderer:" + renderer.hashCode() + "  cpuCrop:" + z16, null);
        d dVar = this.f64941t;
        if (dVar != null) {
            d.h(dVar, false, false, 3, null);
        }
        d fVar = z16 ? new in0.f(this) : new in0.h(this);
        this.f64941t = fVar;
        fVar.i(renderer);
        this.renderer = renderer;
    }

    @Override // hn0.q
    public void z() {
        c cVar;
        d dVar = this.f64941t;
        if (dVar == null || (cVar = dVar.f271217c) == null) {
            return;
        }
        cVar.f328719k = true;
    }

    public CameraPreviewGLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64944w = new ArrayList();
        setSurfaceTextureListener(this);
        F();
    }

    public CameraPreviewGLTextureView(Context context) {
        super(context);
        this.f64944w = new ArrayList();
        setSurfaceTextureListener(this);
        F();
    }
}
