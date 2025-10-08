package ai0;

import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import yh0.o;

/* loaded from: classes13.dex */
public class e extends a {

    /* renamed from: k, reason: collision with root package name */
    public final String f3633k;

    /* renamed from: l, reason: collision with root package name */
    public Surface f3634l;

    /* renamed from: m, reason: collision with root package name */
    public final SurfaceHolder.Callback f3635m;

    public e(o oVar) {
        super(oVar);
        this.f3633k = "SurfaceView_Render_" + hashCode();
        this.f3635m = new d(this);
    }

    @Override // ai0.b
    public Surface getSurface() {
        return this.f3634l;
    }

    @Override // ai0.b
    public void reset() {
        m2.j(this.f3633k, "reset", null);
        SurfaceView f64624g = this.f3630j.getF64624g();
        if (f64624g != null) {
            f64624g.getHolder().removeCallback(this.f3635m);
        }
    }

    @Override // ai0.b
    public void startPlay() {
    }

    @Override // ai0.b
    public void stopPlay(boolean z16) {
    }

    @Override // ai0.a, ai0.b
    public void u(TXCloudVideoView tXCloudVideoView) {
        this.f3630j = tXCloudVideoView;
        SurfaceView f64624g = tXCloudVideoView.getF64624g();
        String str = this.f3633k;
        if (f64624g == null) {
            m2.e(str, "surfaceView = null", null);
            return;
        }
        Surface surface = tXCloudVideoView.getF64624g().getHolder().getSurface();
        if (surface == null || !surface.isValid()) {
            m2.j(str, "onViewRenderSet no valid surface can use", null);
        } else {
            Rect surfaceFrame = tXCloudVideoView.getF64624g().getHolder().getSurfaceFrame();
            m2.j(str, "onViewRenderSet surace valid = " + surface + " width = " + surfaceFrame.width() + " height = " + surfaceFrame.height(), null);
            l(surfaceFrame.width(), surfaceFrame.height());
            this.f3634l = surface;
        }
        tXCloudVideoView.getF64624g().getHolder().addCallback(this.f3635m);
    }
}
