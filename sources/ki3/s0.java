package ki3;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class s0 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f290257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f290258b;

    public s0(t0 t0Var, int i16) {
        this.f290257a = t0Var;
        this.f290258b = i16;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f290257a.f290268d.setVisibility(this.f290258b);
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
