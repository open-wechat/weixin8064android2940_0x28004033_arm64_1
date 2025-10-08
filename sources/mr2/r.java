package mr2;

import android.animation.Animator;
import rd5.t0;

/* loaded from: classes13.dex */
public final class r extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f306347d;

    public r(u uVar) {
        this.f306347d = uVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        u uVar = this.f306347d;
        uVar.f306351e = false;
        if (uVar.f306355i && uVar.f306354h) {
            uVar.D3();
        }
        ((t0) t0.f344539d).B(new t(uVar));
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        u uVar = this.f306347d;
        uVar.f306351e = false;
        if (uVar.f306355i && uVar.f306354h) {
            uVar.D3();
        }
        ((t0) t0.f344539d).B(new t(uVar));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        u uVar = this.f306347d;
        uVar.f306351e = true;
        uVar.B3().P6();
    }
}
