package l5;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* loaded from: classes12.dex */
public class g extends Animation {

    /* renamed from: d */
    public final /* synthetic */ SwipeRefreshLayout f295807d;

    public g(SwipeRefreshLayout swipeRefreshLayout) {
        this.f295807d = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        this.f295807d.setAnimationProgress(f16);
    }
}
