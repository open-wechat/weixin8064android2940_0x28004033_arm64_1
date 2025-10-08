package sz2;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class q0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f359952d = new q0();

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue("translationY");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReNameLabelDialogUIC", "onAnimationUpdate " + ((Float) animatedValue).floatValue(), null);
    }
}
