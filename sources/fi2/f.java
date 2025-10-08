package fi2;

import android.animation.ValueAnimator;
import android.graphics.RadialGradient;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.FrameworkCircleAnimView;

/* loaded from: classes3.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FrameworkCircleAnimView f229524d;

    public f(FrameworkCircleAnimView frameworkCircleAnimView) {
        this.f229524d = frameworkCircleAnimView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        FrameworkCircleAnimView frameworkCircleAnimView = this.f229524d;
        frameworkCircleAnimView.f115183h = animatedFraction <= 0.33f ? (RadialGradient) ph5.n0.Y(frameworkCircleAnimView.f115184i, 0) : animatedFraction <= 0.66f ? (RadialGradient) ph5.n0.Y(frameworkCircleAnimView.f115184i, 1) : (RadialGradient) ph5.n0.Y(frameworkCircleAnimView.f115184i, 2);
        frameworkCircleAnimView.f115189q = (frameworkCircleAnimView.getHeight() - frameworkCircleAnimView.f115185m) * animatedFraction;
        frameworkCircleAnimView.invalidate();
    }
}
