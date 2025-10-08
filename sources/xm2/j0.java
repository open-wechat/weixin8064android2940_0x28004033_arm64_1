package xm2;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;

/* loaded from: classes2.dex */
public final class j0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424979d;

    public j0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        this.f424979d = finderFeedNewSeekBarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout = this.f424979d;
        ViewGroup.LayoutParams layoutParams = finderFeedNewSeekBarLayout.getLoadingView().getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        finderFeedNewSeekBarLayout.getLoadingView().requestLayout();
    }
}
