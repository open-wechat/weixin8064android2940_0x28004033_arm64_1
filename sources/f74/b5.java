package f74;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.ting.TingPlayerHalfProfileDialogFragment;

/* loaded from: classes9.dex */
public final class b5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ TingPlayerHalfProfileDialogFragment f226617d;

    public b5(TingPlayerHalfProfileDialogFragment tingPlayerHalfProfileDialogFragment) {
        this.f226617d = tingPlayerHalfProfileDialogFragment;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f16 != null) {
            f16.floatValue();
        }
        int i16 = TingPlayerHalfProfileDialogFragment.f164632p;
        this.f226617d.getClass();
    }
}
