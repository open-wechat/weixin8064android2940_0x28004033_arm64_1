package fi2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.FrameworkCircleAnimView;

/* loaded from: classes3.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FrameworkCircleAnimView f229528d;

    public g(FrameworkCircleAnimView frameworkCircleAnimView) {
        this.f229528d = frameworkCircleAnimView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f229528d.setAlpha(1.0f - it.getAnimatedFraction());
    }
}
