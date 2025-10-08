package k53;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* loaded from: classes3.dex */
public final class m implements ScaleGestureDetector.OnScaleGestureListener {

    /* renamed from: d */
    public final /* synthetic */ n f286361d;

    public m(n nVar) {
        this.f286361d = nVar;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        kotlin.jvm.internal.o.g(detector, "detector");
        n nVar = this.f286361d;
        nVar.getClass();
        float f16 = 1;
        nVar.a(new o(t.f286382e, f16 + ((detector.getScaleFactor() - f16) * 3.0f), detector.getFocusX(), detector.getFocusY(), null, 16, null));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        kotlin.jvm.internal.o.g(detector, "detector");
        this.f286361d.getClass();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
        kotlin.jvm.internal.o.g(detector, "detector");
        n nVar = this.f286361d;
        nVar.getClass();
        MotionEvent motionEvent = nVar.f286363d;
        if (motionEvent != null) {
            nVar.a(new o(t.f286383f, 0.0f, 0.0f, 0.0f, motionEvent, 14, null));
        }
    }
}
