package h53;

import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* loaded from: classes3.dex */
public final class h implements a {

    /* renamed from: a, reason: collision with root package name */
    public final View f259177a;

    public h(View targetView) {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        this.f259177a = targetView;
    }

    public final void b() {
        AlphaAnimation alphaAnimation;
        View view = this.f259177a;
        if (view.getVisibility() == 0) {
            a("startSwitchAnimation fadeOutAnimation", new Object[0]);
            alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(150);
            alphaAnimation.setAnimationListener(new g(this));
            alphaAnimation.setInterpolator(new AccelerateInterpolator(10.0f));
        } else {
            a("startSwitchAnimation fadeInAnimation", new Object[0]);
            alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(150L);
            alphaAnimation.setAnimationListener(new f(this));
        }
        view.clearAnimation();
        view.startAnimation(alphaAnimation);
    }
}
