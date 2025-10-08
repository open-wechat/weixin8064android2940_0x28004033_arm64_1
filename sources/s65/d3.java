package s65;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.tencent.mm.view.PhotoView;

/* loaded from: classes14.dex */
public class d3 implements Interpolator {

    /* renamed from: a */
    public Interpolator f352386a = new DecelerateInterpolator();

    public d3(PhotoView photoView, w2 w2Var) {
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        Interpolator interpolator = this.f352386a;
        return interpolator != null ? interpolator.getInterpolation(f16) : f16;
    }
}
