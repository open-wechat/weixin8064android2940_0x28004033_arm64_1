package r05;

import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f341339d;

    public e(View view) {
        this.f341339d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = this.f341339d;
        if (view == null) {
            return;
        }
        view.setTranslationY(fFloatValue);
    }
}
