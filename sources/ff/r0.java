package ff;

import android.view.ScaleGestureDetector;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class r0 implements ScaleGestureDetector.OnScaleGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public float f228599d;

    /* renamed from: e, reason: collision with root package name */
    public float f228600e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f228601f;

    public r0(i0 i0Var) {
        this.f228601f = i0Var;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        i0 i0Var = this.f228601f;
        int maxZoom = i0Var.f228509i.getMaxZoom();
        if (maxZoom <= 0) {
            return false;
        }
        float scaleFactor = scaleGestureDetector.getScaleFactor() - this.f228599d;
        this.f228599d = scaleGestureDetector.getScaleFactor();
        float fA = a4.a.a(this.f228600e + scaleFactor, 0.0f, 1.0f);
        this.f228600e = fA;
        if (i0Var.f228509i != null) {
            int i16 = (int) (fA * maxZoom);
            m2.j(i0Var.x(), "onScale, maxZoom: %d, scaleFactor: %f, scale: %d", Integer.valueOf(maxZoom), Float.valueOf(this.f228600e), Integer.valueOf(i16));
            i0Var.f228509i.setZoom(i16);
            i0Var.f228507g.e().a(i16);
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.f228599d = scaleGestureDetector.getScaleFactor();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }
}
