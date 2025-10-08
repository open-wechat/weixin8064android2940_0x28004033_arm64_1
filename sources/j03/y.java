package j03;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class y implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f275373a = new x(this);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f275374b;

    public y(p pVar) {
        this.f275374b = pVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        p pVar = this.f275374b;
        pVar.f275356v.setVisibility(0);
        pVar.f275356v.postDelayed(this.f275373a, 4000L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
