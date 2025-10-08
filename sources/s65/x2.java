package s65;

import android.view.ScaleGestureDetector;
import com.tencent.mm.view.PhotoView;

/* loaded from: classes10.dex */
public class x2 implements ScaleGestureDetector.OnScaleGestureListener {

    /* renamed from: d */
    public final /* synthetic */ PhotoView f352668d;

    public x2(PhotoView photoView) {
        this.f352668d = photoView;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
            return false;
        }
        PhotoView photoView = this.f352668d;
        photoView.E *= scaleFactor;
        photoView.f200068o.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        photoView.u();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }
}
