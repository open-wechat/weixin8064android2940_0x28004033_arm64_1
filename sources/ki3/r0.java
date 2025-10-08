package ki3;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class r0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ t0 f290215a;

    /* renamed from: b */
    public final /* synthetic */ int f290216b;

    public r0(t0 t0Var, int i16) {
        this.f290215a = t0Var;
        this.f290216b = i16;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f290215a.f290268d.setVisibility(this.f290216b);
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
