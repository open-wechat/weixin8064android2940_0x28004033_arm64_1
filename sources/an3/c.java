package an3;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes14.dex */
public final class c implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f4649d;

    /* renamed from: e */
    public final /* synthetic */ boolean f4650e;

    public c(BaseBoxDialogView baseBoxDialogView, boolean z16) {
        this.f4649d = baseBoxDialogView;
        this.f4650e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseBoxDialogView baseBoxDialogView = this.f4649d;
        boolean z16 = this.f4650e;
        baseBoxDialogView.T = z16;
        View view = baseBoxDialogView.f149352n;
        if (view == null) {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
        baseBoxDialogView.f149376z = view.getTranslationY();
        s sVar = baseBoxDialogView.f149365u;
        baseBoxDialogView.f149369w = sVar != null ? sVar.getBackgroundTransY() : 0.0f;
        baseBoxDialogView.f149370w1 = z16 ? 2 : 1;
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
