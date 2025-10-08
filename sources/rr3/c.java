package rr3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class c extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdLandingPageRandomPickCardView f348761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f348762f;

    public c(AdLandingPageRandomPickCardView adLandingPageRandomPickCardView, kotlin.jvm.internal.h0 h0Var) {
        this.f348761e = adLandingPageRandomPickCardView;
        this.f348762f = h0Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView$checkStartFlipToGoneToVisibleAnim$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = AdLandingPageRandomPickCardView.f152955v;
        SnsMethodCalculate.markStartTimeMs("access$setMSelectCardId$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = this.f348761e;
        adLandingPageRandomPickCardView.f152956q = "";
        SnsMethodCalculate.markEndTimeMs("access$setMSelectCardId$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        if (!this.f206450d) {
            List list = (List) this.f348762f.f292782d;
            SnsMethodCalculate.markStartTimeMs("access$startUnPickedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
            Animator animatorN = adLandingPageRandomPickCardView.n(list);
            SnsMethodCalculate.markEndTimeMs("access$startUnPickedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
            SnsMethodCalculate.markStartTimeMs("access$setMUnPickedCardAnim$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
            adLandingPageRandomPickCardView.f152958s = animatorN;
            SnsMethodCalculate.markEndTimeMs("access$setMUnPickedCardAnim$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView$checkStartFlipToGoneToVisibleAnim$1$1");
    }
}
