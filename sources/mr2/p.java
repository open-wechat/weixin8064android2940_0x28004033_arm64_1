package mr2;

import android.animation.Animator;

/* loaded from: classes13.dex */
public final class p extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f306345d;

    public p(u uVar) {
        this.f306345d = uVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        u uVar = this.f306345d;
        uVar.f306352f = false;
        uVar.B3().Q6(true);
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        u uVar = this.f306345d;
        uVar.f306352f = false;
        uVar.B3().Q6(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        u uVar = this.f306345d;
        uVar.B3().P6();
        uVar.f306352f = true;
    }
}
