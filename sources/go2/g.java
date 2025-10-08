package go2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.view.indictor.FinderPageIndicatorView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPageIndicatorView f254812d;

    public g(FinderPageIndicatorView finderPageIndicatorView) {
        this.f254812d = finderPageIndicatorView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FinderPageIndicatorView finderPageIndicatorView = this.f254812d;
        finderPageIndicatorView.f124402h = fFloatValue;
        finderPageIndicatorView.invalidate();
    }
}
