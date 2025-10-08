package rr3;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public final class b extends Handler {

    /* renamed from: a */
    public final /* synthetic */ AdLandingPagePickCardTipView f348758a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AdLandingPagePickCardTipView adLandingPagePickCardTipView, Looper looper) {
        super(looper);
        this.f348758a = adLandingPagePickCardTipView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$mUIHandler$1");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("AdLandingPagePickCardTipView", "handleMessage, msg=" + msg.what, null);
        int i16 = msg.what;
        AdLandingPagePickCardTipView adLandingPagePickCardTipView = this.f348758a;
        if (i16 == 1) {
            int i17 = AdLandingPagePickCardTipView.f152946n;
            SnsMethodCalculate.markStartTimeMs("access$getMTextStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            LinearLayout linearLayout = adLandingPagePickCardTipView.f152948e;
            SnsMethodCalculate.markEndTimeMs("access$getMTextStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            if (linearLayout != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f, 1.0f);
                q.f348820a.a(linearLayout, objectAnimatorOfFloat);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.start();
            }
            SnsMethodCalculate.markStartTimeMs("access$getMBtnStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            RoundedCornerFrameLayout roundedCornerFrameLayout = adLandingPagePickCardTipView.f152949f;
            SnsMethodCalculate.markEndTimeMs("access$getMBtnStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            if (roundedCornerFrameLayout != null) {
                roundedCornerFrameLayout.setAlpha(0.0f);
            }
            SnsMethodCalculate.markStartTimeMs("access$getMAdLandingPageEggCardHelper$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = adLandingPagePickCardTipView.f152953m;
            SnsMethodCalculate.markEndTimeMs("access$getMAdLandingPageEggCardHelper$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            if (i0Var != null) {
                i0Var.L(false, false);
            }
            sendEmptyMessageDelayed(2, 5000L);
        } else if (i16 == 2) {
            int i18 = AdLandingPagePickCardTipView.f152946n;
            SnsMethodCalculate.markStartTimeMs("access$getMTextStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            LinearLayout linearLayout2 = adLandingPagePickCardTipView.f152948e;
            SnsMethodCalculate.markEndTimeMs("access$getMTextStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            if (linearLayout2 != null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout2, "alpha", 1.0f, 0.0f);
                q.f348820a.a(linearLayout2, objectAnimatorOfFloat2);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.start();
            }
            SnsMethodCalculate.markStartTimeMs("access$getMBtnStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            RoundedCornerFrameLayout roundedCornerFrameLayout2 = adLandingPagePickCardTipView.f152949f;
            SnsMethodCalculate.markEndTimeMs("access$getMBtnStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            if (roundedCornerFrameLayout2 != null) {
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(roundedCornerFrameLayout2, "alpha", 0.0f, 1.0f);
                q.f348820a.a(roundedCornerFrameLayout2, objectAnimatorOfFloat3);
                objectAnimatorOfFloat3.setStartDelay(100L);
                objectAnimatorOfFloat3.setDuration(300L);
                objectAnimatorOfFloat3.start();
            }
            sendEmptyMessageDelayed(3, 5000L);
        } else if (i16 == 3) {
            int i19 = AdLandingPagePickCardTipView.f152946n;
            SnsMethodCalculate.markStartTimeMs("access$getMTextStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            LinearLayout linearLayout3 = adLandingPagePickCardTipView.f152948e;
            SnsMethodCalculate.markEndTimeMs("access$getMTextStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            if (linearLayout3 != null && linearLayout3.getAlpha() > 0.0f) {
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout3, "alpha", adLandingPagePickCardTipView.getAlpha(), 0.0f);
                q.f348820a.a(linearLayout3, objectAnimatorOfFloat4);
                objectAnimatorOfFloat4.setDuration(300L);
                objectAnimatorOfFloat4.start();
            }
            SnsMethodCalculate.markStartTimeMs("access$getMBtnStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            RoundedCornerFrameLayout roundedCornerFrameLayout3 = adLandingPagePickCardTipView.f152949f;
            SnsMethodCalculate.markEndTimeMs("access$getMBtnStyleTipLayout$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            if (roundedCornerFrameLayout3 != null) {
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(roundedCornerFrameLayout3, "alpha", 1.0f, 0.0f);
                q.f348820a.a(roundedCornerFrameLayout3, objectAnimatorOfFloat5);
                objectAnimatorOfFloat5.addListener(new a(adLandingPagePickCardTipView));
                objectAnimatorOfFloat5.setDuration(300L);
                objectAnimatorOfFloat5.start();
            }
            SnsMethodCalculate.markStartTimeMs("access$getMAdLandingPageEggCardHelper$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var2 = adLandingPagePickCardTipView.f152953m;
            SnsMethodCalculate.markEndTimeMs("access$getMAdLandingPageEggCardHelper$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            if (i0Var2 != null) {
                i0Var2.L(true, true);
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$mUIHandler$1");
    }
}
