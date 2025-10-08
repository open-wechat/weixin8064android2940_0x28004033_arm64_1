package dn0;

import android.content.Context;
import android.opengl.EGLContext;
import android.view.Surface;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class k extends CameraPreviewGLSurfaceView {

    /* renamed from: h, reason: collision with root package name */
    public Context f215064h;

    /* renamed from: i, reason: collision with root package name */
    public Surface f215065i;

    /* renamed from: m, reason: collision with root package name */
    public int f215066m;

    /* renamed from: n, reason: collision with root package name */
    public int f215067n;

    /* renamed from: o, reason: collision with root package name */
    public hn0.k f215068o;

    /* renamed from: p, reason: collision with root package name */
    public final String f215069p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context mContext, Surface surface, int i16, int i17) {
        super(mContext, null);
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f215064h = mContext;
        this.f215065i = surface;
        this.f215066m = i16;
        this.f215067n = i17;
        this.f215069p = "MicroMsg.CameraPreviewSurfaceRenderView";
        this.f215068o = new hn0.k();
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public EGLContext getEGLContext() {
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            return kVar.getEGLContext();
        }
        return null;
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public v63.o getFrameDataCallback() {
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            return kVar.getFrameDataCallback();
        }
        return null;
    }

    public final Context getMContext() {
        return this.f215064h;
    }

    public final int getMHeight() {
        return this.f215067n;
    }

    public final int getMWidth() {
        return this.f215066m;
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public lm0.c getPreviewTexture() {
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            return kVar.getPreviewTexture();
        }
        return null;
    }

    public final Surface getSurface() {
        return this.f215065i;
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public void l(di5.l lVar) {
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            kVar.l(lVar);
        }
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public void n() {
        m2.o(this.f215069p, "tryStopCameraPreview", new Object[0]);
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            kVar.n();
        }
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public void p(wm0.c cameraConfig) {
        kotlin.jvm.internal.o.g(cameraConfig, "cameraConfig");
        m2.o(this.f215069p, "updateCameraConfig:" + cameraConfig, new Object[0]);
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            kVar.p(cameraConfig);
        }
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public void release() {
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            m2.o("MicroMsg.CameraPreviewGLTextureRender", "onSurfaceDestroyed", new Object[0]);
            kVar.f263405m = false;
            kVar.t(new hn0.f(kVar));
        }
        hn0.k kVar2 = this.f215068o;
        if (kVar2 != null) {
            kVar2.release();
        }
        this.f215068o = null;
    }

    @Override // android.opengl.GLSurfaceView, hn0.r
    public void requestRender() {
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            kVar.t(new hn0.i(kVar));
        }
    }

    public final void setMContext(Context context) {
        kotlin.jvm.internal.o.g(context, "<set-?>");
        this.f215064h = context;
    }

    public final void setMHeight(int i16) {
        this.f215067n = i16;
    }

    public final void setMWidth(int i16) {
        this.f215066m = i16;
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public void setOnDrawListener(di5.l lVar) {
        m2.o(this.f215069p, "setOnDrawListener", new Object[0]);
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            kVar.setOnDrawListener(lVar);
        }
    }

    public final void setSurface(Surface surface) {
        kotlin.jvm.internal.o.g(surface, "<set-?>");
        this.f215065i = surface;
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.r
    public void t(di5.a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            kVar.t(r16);
        }
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public void u(pm0.c renderer, boolean z16) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            kVar.u(renderer, false);
        }
        hn0.k kVar2 = this.f215068o;
        if (kVar2 != null) {
            Surface surface = this.f215065i;
            int i16 = this.f215066m;
            int i17 = this.f215067n;
            m2.j("MicroMsg.CameraPreviewGLTextureRender", "onSurfaceAvailable, surface:" + surface + ", width:" + i16 + ", height:" + i17 + ", handler: " + kVar2.f263402g, null);
            if (kVar2.f263402g == null) {
                kVar2.a();
            }
            if (surface != null) {
                kVar2.t(new hn0.e(kVar2, i16, i17, surface));
            }
        }
        hn0.k kVar3 = this.f215068o;
        if (kVar3 != null) {
            Surface surface2 = this.f215065i;
            int i18 = this.f215066m;
            int i19 = this.f215067n;
            m2.j("MicroMsg.CameraPreviewGLTextureRender", "onSurfaceSizeChanged, surface:" + surface2 + ", width:" + i18 + ", height:" + i19, null);
            kVar3.t(new hn0.g(kVar3, i18, i19));
        }
    }

    @Override // com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView, hn0.q
    public void z() {
        hn0.k kVar = this.f215068o;
        if (kVar != null) {
            kVar.z();
        }
    }
}
