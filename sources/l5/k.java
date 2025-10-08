package l5;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* loaded from: classes12.dex */
public class k extends Animation {

    /* renamed from: d */
    public final /* synthetic */ SwipeRefreshLayout f295813d;

    public k(SwipeRefreshLayout swipeRefreshLayout) {
        this.f295813d = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        SwipeRefreshLayout swipeRefreshLayout = this.f295813d;
        swipeRefreshLayout.getClass();
        int iAbs = swipeRefreshLayout.B - Math.abs(swipeRefreshLayout.A);
        swipeRefreshLayout.setTargetOffsetTopAndBottom((swipeRefreshLayout.f8055z + ((int) ((iAbs - r0) * f16))) - swipeRefreshLayout.f8053x.getTop());
        e eVar = swipeRefreshLayout.D;
        float f17 = 1.0f - f16;
        d dVar = eVar.f295800d;
        if (f17 != dVar.f295791p) {
            dVar.f295791p = f17;
        }
        eVar.invalidateSelf();
    }
}
