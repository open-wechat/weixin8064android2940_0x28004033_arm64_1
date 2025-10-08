package rr3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ AdLandingPageRandomPickCardView f348773e;

    public d(AdLandingPageRandomPickCardView adLandingPageRandomPickCardView) {
        this.f348773e = adLandingPageRandomPickCardView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView$setSelectWithAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f348773e.setEnabled(true);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView$setSelectWithAnim$1");
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView$setSelectWithAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f206450d = false;
        this.f348773e.setEnabled(false);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView$setSelectWithAnim$1");
    }
}
