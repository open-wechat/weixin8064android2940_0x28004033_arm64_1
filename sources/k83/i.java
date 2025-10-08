package k83;

import android.animation.Animator;

/* loaded from: classes10.dex */
public final class i implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ j f287426d;

    public i(j jVar) {
        this.f287426d = jVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f287426d.f287461r;
        if (e4Var != null) {
            e4Var.c(5000L, 5000L);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
