package p55;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;

/* loaded from: classes6.dex */
public final class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ NestedBounceView f324515d;

    /* renamed from: e */
    public final /* synthetic */ View f324516e;

    public z(NestedBounceView nestedBounceView, View view) {
        this.f324515d = nestedBounceView;
        this.f324516e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        this.f324515d.a(this.f324516e, ((Integer) animatedValue).intValue());
    }
}
