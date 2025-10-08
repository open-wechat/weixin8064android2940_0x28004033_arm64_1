package k43;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes3.dex */
public final class r implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ u f286268d;

    public r(u uVar) {
        this.f286268d = uVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f286268d.f286271d;
        if (view != null) {
            view.setLayerType(0, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f286268d.f286271d;
        if (view != null) {
            view.setLayerType(2, null);
        }
    }
}
