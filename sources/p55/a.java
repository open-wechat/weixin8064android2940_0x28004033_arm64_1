package p55;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.widget.pulldown.AppLayoutPullDownBehavior;

/* loaded from: classes3.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ AppLayoutPullDownBehavior f324470d;

    /* renamed from: e */
    public final /* synthetic */ View f324471e;

    public a(AppLayoutPullDownBehavior appLayoutPullDownBehavior, View view) {
        this.f324470d = appLayoutPullDownBehavior;
        this.f324471e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        this.f324470d.getClass();
        View child = this.f324471e;
        kotlin.jvm.internal.o.g(child, "child");
        child.setTranslationY(iIntValue);
    }
}
