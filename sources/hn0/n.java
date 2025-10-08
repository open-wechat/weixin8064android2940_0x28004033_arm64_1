package hn0;

import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLTextureView;
import oh5.f0;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CameraPreviewGLTextureView f263414d;

    /* renamed from: e */
    public final /* synthetic */ int f263415e;

    /* renamed from: f */
    public final /* synthetic */ int f263416f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(CameraPreviewGLTextureView cameraPreviewGLTextureView, int i16, int i17) {
        super(0);
        this.f263414d = cameraPreviewGLTextureView;
        this.f263415e = i16;
        this.f263416f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f263415e;
        CameraPreviewGLTextureView cameraPreviewGLTextureView = this.f263414d;
        cameraPreviewGLTextureView.f64936o = i16;
        cameraPreviewGLTextureView.f64937p = this.f263416f;
        pm0.c renderer = cameraPreviewGLTextureView.getRenderer();
        if (renderer != null) {
            renderer.t(cameraPreviewGLTextureView.f64936o, cameraPreviewGLTextureView.f64937p);
        }
        return f0.f319900a;
    }
}
