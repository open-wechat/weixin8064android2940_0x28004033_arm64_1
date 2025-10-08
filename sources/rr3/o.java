package rr3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f348798e;

    public o(kotlin.jvm.internal.h0 h0Var) {
        this.f348798e = h0Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder$startNonePickedAnim$2");
        kotlin.jvm.internal.o.g(animation, "animation");
        if (!this.f206450d) {
            ((Animator) this.f348798e.f292782d).start();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder$startNonePickedAnim$2");
    }
}
