package fo3;

import android.animation.Animator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class k implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Animator.AnimatorListener f232426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232427e;

    public k(Animator.AnimatorListener animatorListener, ScanCodeMaskView scanCodeMaskView) {
        this.f232426d = animatorListener;
        this.f232427e = scanCodeMaskView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f232427e.I.cancel();
        Animator.AnimatorListener animatorListener = this.f232426d;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.ScanCodeMaskView", "onViewDestroy onAnimationEnd", null);
        this.f232427e.I.cancel();
        Animator.AnimatorListener animatorListener = this.f232426d;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Animator.AnimatorListener animatorListener = this.f232426d;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Animator.AnimatorListener animatorListener = this.f232426d;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(animation);
        }
    }
}
