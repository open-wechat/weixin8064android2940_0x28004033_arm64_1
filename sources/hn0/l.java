package hn0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraPreviewGLTextureView f263408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f263409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263410f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f263411g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f263412h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(CameraPreviewGLTextureView cameraPreviewGLTextureView, SurfaceTexture surfaceTexture, int i16, int i17, SurfaceTexture surfaceTexture2) {
        super(0);
        this.f263408d = cameraPreviewGLTextureView;
        this.f263409e = surfaceTexture;
        this.f263410f = i16;
        this.f263411g = i17;
        this.f263412h = surfaceTexture2;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTexture = this.f263409e;
        CameraPreviewGLTextureView cameraPreviewGLTextureView = this.f263408d;
        cameraPreviewGLTextureView.f64934m = surfaceTexture;
        int i16 = this.f263410f;
        cameraPreviewGLTextureView.f64936o = i16;
        int i17 = this.f263411g;
        cameraPreviewGLTextureView.f64937p = i17;
        Surface surface = new Surface(cameraPreviewGLTextureView.f64934m);
        cameraPreviewGLTextureView.f64935n = surface;
        cameraPreviewGLTextureView.f64933i = um0.g.l(um0.i.f374260a, surface, null, 0, 0, null, 16, null);
        pm0.c renderer = cameraPreviewGLTextureView.getRenderer();
        if (renderer != null) {
            renderer.onSurfaceCreated(null, null);
        }
        pm0.c renderer2 = cameraPreviewGLTextureView.getRenderer();
        if (renderer2 != null) {
            renderer2.t(i16, i17);
        }
        pm0.c renderer3 = cameraPreviewGLTextureView.getRenderer();
        if (renderer3 != null) {
            renderer3.k(true);
        }
        super/*com.tencent.mm.media.widget.camerarecordview.preview.CameraObservableTextureView*/.onSurfaceTextureAvailable(this.f263412h, i16, i17);
        cameraPreviewGLTextureView.f64942u = true;
        m2.j("MicroMsg.CameraPreviewGLTextureView", "previewCallback?.invoke", null);
        di5.l lVar = cameraPreviewGLTextureView.f64943v;
        if (lVar != null) {
            in0.d dVar = cameraPreviewGLTextureView.f64941t;
            lVar.invoke(dVar != null ? dVar.b() : null);
        }
        return f0.f319900a;
    }
}
