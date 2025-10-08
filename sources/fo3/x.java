package fo3;

import android.animation.Animator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;

/* loaded from: classes7.dex */
public final class x implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232498d;

    public x(ScanCodeMaskView scanCodeMaskView) {
        this.f232498d = scanCodeMaskView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = ScanCodeMaskView.f150347l1;
        ScanCodeMaskView scanCodeMaskView = this.f232498d;
        scanCodeMaskView.S.d();
        scanCodeMaskView.S.c(0L, 3350L);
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
