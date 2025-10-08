package su3;

import android.animation.Animator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class g0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f359098d;

    public g0(s0 s0Var) {
        this.f359098d = s0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doPAGInterruptAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        s0 s0Var = this.f359098d;
        FrameLayout frameLayoutE = s0.e(s0Var);
        if (frameLayoutE != null) {
            frameLayoutE.setAlpha(0.0f);
        }
        FrameLayout frameLayoutE2 = s0.e(s0Var);
        if (frameLayoutE2 != null) {
            frameLayoutE2.setVisibility(8);
        }
        m2.s("SlideFullCardBreakFrameUICtrl", "doPAGInterruptAnim onAnimationCancel", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doPAGInterruptAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doPAGInterruptAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        s0 s0Var = this.f359098d;
        FrameLayout frameLayoutE = s0.e(s0Var);
        if (frameLayoutE != null) {
            frameLayoutE.setAlpha(0.0f);
        }
        FrameLayout frameLayoutE2 = s0.e(s0Var);
        if (frameLayoutE2 != null) {
            frameLayoutE2.setVisibility(8);
        }
        t tVarC = s0.c(s0Var);
        if (tVarC != null) {
            tVarC.y(1.0f);
        }
        t tVarC2 = s0.c(s0Var);
        if (tVarC2 != null) {
            tVarC2.o(false);
        }
        m2.j("SlideFullCardBreakFrameUICtrl", "doPAGInterruptAnim onAnimationEnd", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doPAGInterruptAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doPAGInterruptAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doPAGInterruptAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doPAGInterruptAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        FrameLayout frameLayoutE = s0.e(this.f359098d);
        if (frameLayoutE != null) {
            frameLayoutE.setAlpha(1.0f);
        }
        m2.j("SlideFullCardBreakFrameUICtrl", "doPAGInterruptAnim onAnimationStart", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$doPAGInterruptAnim$1");
    }
}
