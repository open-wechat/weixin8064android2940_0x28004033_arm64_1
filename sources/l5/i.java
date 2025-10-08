package l5;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* loaded from: classes12.dex */
public class i extends Animation {

    /* renamed from: d */
    public final /* synthetic */ int f295809d;

    /* renamed from: e */
    public final /* synthetic */ int f295810e;

    /* renamed from: f */
    public final /* synthetic */ SwipeRefreshLayout f295811f;

    public i(SwipeRefreshLayout swipeRefreshLayout, int i16, int i17) {
        this.f295811f = swipeRefreshLayout;
        this.f295809d = i16;
        this.f295810e = i17;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        this.f295811f.D.setAlpha((int) (this.f295809d + ((this.f295810e - r0) * f16)));
    }
}
