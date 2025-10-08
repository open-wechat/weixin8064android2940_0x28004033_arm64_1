package ki3;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class d2 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ f2 f290000a;

    /* renamed from: b */
    public final /* synthetic */ int f290001b;

    public d2(f2 f2Var, int i16) {
        this.f290000a = f2Var;
        this.f290001b = i16;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f290000a.f290038d.setVisibility(this.f290001b);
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
