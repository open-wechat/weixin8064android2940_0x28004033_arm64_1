package rr3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m extends cv3.f {
    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder$createUnPickedCardCycleAnim$3$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        if (!this.f206450d) {
            animation.setStartDelay(1500L);
            animation.start();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder$createUnPickedCardCycleAnim$3$1$1");
    }
}
