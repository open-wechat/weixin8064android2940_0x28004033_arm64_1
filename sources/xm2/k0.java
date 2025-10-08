package xm2;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class k0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f425014d;

    public k0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        this.f425014d = finderFeedNewSeekBarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout = this.f425014d;
        View loadingView = finderFeedNewSeekBarLayout.getLoadingView();
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList);
        ie0.a.d(loadingView, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout$showLoading$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        loadingView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(loadingView, "com/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout$showLoading$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        finderFeedNewSeekBarLayout.getLoadingView().requestLayout();
    }
}
