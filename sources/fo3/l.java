package fo3;

import android.animation.Animator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;

/* loaded from: classes13.dex */
public final class l implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232430d;

    public l(ScanCodeMaskView scanCodeMaskView) {
        this.f232430d = scanCodeMaskView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.plugin.scanner.view.w0 successAnimationListener = this.f232430d.getSuccessAnimationListener();
        if (successAnimationListener != null) {
            successAnimationListener.b(!r2.N);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.plugin.scanner.view.w0 successAnimationListener = this.f232430d.getSuccessAnimationListener();
        if (successAnimationListener != null) {
            successAnimationListener.c();
        }
    }
}
