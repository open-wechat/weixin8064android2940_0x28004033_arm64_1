package o91;

import android.app.Activity;
import android.view.animation.Animation;

/* loaded from: classes6.dex */
public final class h0 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f317393a;

    public h0(i0 i0Var) {
        this.f317393a = i0Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Activity activityA = mt4.a.a(this.f317393a.getContext());
        if (activityA != null) {
            s35.m.b(activityA).e();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
