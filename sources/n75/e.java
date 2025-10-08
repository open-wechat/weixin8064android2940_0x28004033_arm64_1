package n75;

import android.animation.ValueAnimator;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ f f309346d;

    public e(f fVar) {
        this.f309346d = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        WxRefreshLayout wxRefreshLayout = this.f309346d.f309347a;
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        wxRefreshLayout.t(((Integer) animatedValue).intValue(), false);
    }
}
