package ki3;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class e2 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f290016a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f290017b;

    public e2(f2 f2Var, int i16) {
        this.f290016a = f2Var;
        this.f290017b = i16;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f290016a.f290038d.setVisibility(this.f290017b);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
