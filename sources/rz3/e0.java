package rz3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ImproveOverScrollView f351176d;

    public e0(ImproveOverScrollView improveOverScrollView) {
        this.f351176d = improveOverScrollView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView$hideTopLoadingView$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView$hideTopLoadingView$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView$hideTopLoadingView$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = ImproveOverScrollView.f159247y;
        SnsMethodCalculate.markStartTimeMs("access$setShouldExecHideAnimation$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        ImproveOverScrollView improveOverScrollView = this.f351176d;
        improveOverScrollView.f159263v = false;
        SnsMethodCalculate.markEndTimeMs("access$setShouldExecHideAnimation$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        SnsMethodCalculate.markStartTimeMs("access$setLastOffset$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        improveOverScrollView.f159265x = 0.0f;
        SnsMethodCalculate.markEndTimeMs("access$setLastOffset$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView$hideTopLoadingView$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView$hideTopLoadingView$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView$hideTopLoadingView$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView$hideTopLoadingView$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView$hideTopLoadingView$1");
    }
}
