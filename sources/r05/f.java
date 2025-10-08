package r05;

import android.animation.Animator;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ j f341340d;

    /* renamed from: e */
    public final /* synthetic */ float f341341e;

    public f(j jVar, float f16) {
        this.f341340d = jVar;
        this.f341341e = f16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        this.f341340d.f341358f = this.f341341e;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
    }
}
