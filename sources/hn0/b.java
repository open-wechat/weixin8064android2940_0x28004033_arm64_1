package hn0;

import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import javax.microedition.khronos.opengles.GL10;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraPreviewGLSurfaceView f263382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GL10 f263383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263384f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f263385g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView, GL10 gl10, int i16, int i17) {
        super(0);
        this.f263382d = cameraPreviewGLSurfaceView;
        this.f263383e = gl10;
        this.f263384f = i16;
        this.f263385g = i17;
    }

    @Override // di5.a
    public Object invoke() {
        lm0.c cVarC;
        StringBuilder sb6 = new StringBuilder("previewController initRender  ");
        CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView = this.f263382d;
        sb6.append(cameraPreviewGLSurfaceView.f64930d == null);
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", sb6.toString(), new Object[0]);
        in0.d dVar = cameraPreviewGLSurfaceView.f64931e;
        int i16 = this.f263385g;
        int i17 = this.f263384f;
        if (dVar != null) {
            dVar.e(this.f263383e, i17, i16);
        }
        in0.d dVar2 = cameraPreviewGLSurfaceView.f64931e;
        if (dVar2 != null && (cVarC = dVar2.c()) != null) {
            cVarC.f298751m = i17;
            cVarC.f298752n = i16;
        }
        cameraPreviewGLSurfaceView.f64932f = true;
        if (cameraPreviewGLSurfaceView.f64930d != null) {
            StringBuilder sb7 = new StringBuilder("callback.invoke  ");
            in0.d dVar3 = cameraPreviewGLSurfaceView.f64931e;
            sb7.append(dVar3 != null ? dVar3.b() : null);
            m2.o("MicroMsg.CameraPreviewGLSurfaceView", sb7.toString(), new Object[0]);
            di5.l lVar = cameraPreviewGLSurfaceView.f64930d;
            if (lVar != null) {
                in0.d dVar4 = cameraPreviewGLSurfaceView.f64931e;
                lVar.invoke(dVar4 != null ? dVar4.b() : null);
            }
        }
        return f0.f319900a;
    }
}
