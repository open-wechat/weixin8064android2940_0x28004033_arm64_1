package an3;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes14.dex */
public final class m implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f4695d;

    /* renamed from: e */
    public final /* synthetic */ float f4696e;

    /* renamed from: f */
    public final /* synthetic */ float f4697f;

    public m(BaseBoxDialogView baseBoxDialogView, float f16, float f17) {
        this.f4695d = baseBoxDialogView;
        this.f4696e = f16;
        this.f4697f = f17;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f4695d.U = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseBoxDialogView baseBoxDialogView = this.f4695d;
        u uVar = baseBoxDialogView.f149361s;
        if (uVar != null) {
            uVar.f();
        }
        baseBoxDialogView.V = true;
        baseBoxDialogView.U = false;
        View view = baseBoxDialogView.f149352n;
        if (view != null) {
            view.getTranslationY();
        } else {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseBoxDialogView baseBoxDialogView = this.f4695d;
        u uVar = baseBoxDialogView.f149361s;
        if (uVar != null) {
            uVar.a(baseBoxDialogView.f149374y, this.f4696e, this.f4697f);
        }
    }
}
