package f74;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.ting.TingPlayerHalfProfileDialogFragment;

/* loaded from: classes9.dex */
public final class d5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayerHalfProfileDialogFragment f226654d;

    public d5(TingPlayerHalfProfileDialogFragment tingPlayerHalfProfileDialogFragment) {
        this.f226654d = tingPlayerHalfProfileDialogFragment;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        int i16 = TingPlayerHalfProfileDialogFragment.f164632p;
        TingPlayerHalfProfileDialogFragment tingPlayerHalfProfileDialogFragment = this.f226654d;
        tingPlayerHalfProfileDialogFragment.getClass();
        if (fFloatValue == 1.0f) {
            tingPlayerHalfProfileDialogFragment.getClass();
            tingPlayerHalfProfileDialogFragment.getClass();
        }
    }
}
