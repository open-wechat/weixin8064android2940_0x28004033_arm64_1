package rr3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class a extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagePickCardTipView f348757e;

    public a(AdLandingPagePickCardTipView adLandingPagePickCardTipView) {
        this.f348757e = adLandingPagePickCardTipView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$mUIHandler$1$handleMessage$6$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("AdLandingPagePickCardTipView", "onHideAnimEnd, gone tipView", null);
        this.f348757e.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$mUIHandler$1$handleMessage$6$1$1");
    }
}
