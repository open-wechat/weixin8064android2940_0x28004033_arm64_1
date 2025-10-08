package be3;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class j0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f14755d;

    public j0(q0 q0Var) {
        this.f14755d = q0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.PalmPrintPreviewUIC", "[setEnterAnimation] on scaleAnim end, enter anim finished!", null);
        this.f14755d.f14789s = true;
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
