package rr3;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f348819e;

    public p(kotlin.jvm.internal.h0 h0Var) {
        this.f348819e = h0Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder$startUnPickedCardGoneToVisibleAnim$3$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        c0 c0Var = (c0) this.f348819e.f292782d;
        View viewJ = c0Var != null ? c0Var.j() : null;
        if (viewJ != null) {
            viewJ.setEnabled(true);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder$startUnPickedCardGoneToVisibleAnim$3$1");
    }
}
