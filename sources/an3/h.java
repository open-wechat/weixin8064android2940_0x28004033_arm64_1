package an3;

import android.animation.Animator;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes14.dex */
public final class h implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f4661d;

    /* renamed from: e */
    public final /* synthetic */ int f4662e;

    public h(BaseBoxDialogView baseBoxDialogView, int i16) {
        this.f4661d = baseBoxDialogView;
        this.f4662e = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f4661d.U = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseBoxDialogView baseBoxDialogView = this.f4661d;
        baseBoxDialogView.U = false;
        baseBoxDialogView.f149370w1 = 0;
        u uVar = baseBoxDialogView.f149361s;
        if (uVar != null) {
            uVar.e();
        }
        x3.h(new g(baseBoxDialogView, this.f4662e));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        u uVar = this.f4661d.f149361s;
        if (uVar != null) {
            uVar.c();
        }
    }
}
