package p55;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.widget.pulldown.HorizontalNestedBounceView;

/* loaded from: classes7.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalNestedBounceView f324478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f324479e;

    public g(HorizontalNestedBounceView horizontalNestedBounceView, View view) {
        this.f324478d = horizontalNestedBounceView;
        this.f324479e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        this.f324478d.a(this.f324479e, ((Integer) animatedValue).intValue());
    }
}
