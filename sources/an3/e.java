package an3;

import android.animation.Animator;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes14.dex */
public final class e implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f4654d;

    public e(BaseBoxDialogView baseBoxDialogView) {
        this.f4654d = baseBoxDialogView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseBoxDialogView baseBoxDialogView = this.f4654d;
        baseBoxDialogView.f149370w1 = 1;
        s sVar = baseBoxDialogView.f149365u;
        baseBoxDialogView.f149369w = sVar != null ? sVar.getBackgroundTransY() : 0.0f;
        s sVar2 = baseBoxDialogView.f149365u;
        if (sVar2 != null) {
            sVar2.getBackgroundTransY();
        }
        s sVar3 = baseBoxDialogView.f149365u;
        if (sVar3 != null) {
            sVar3.getMarkViewTransY();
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
