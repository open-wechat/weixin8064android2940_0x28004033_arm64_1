package aw3;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.g0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f10180d;

    public o(p pVar) {
        this.f10180d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$7$1");
        g0 g0Var = (g0) GLTwistRoateCardsView.h(this.f10180d.f10181d);
        g0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$9");
        i0 i0Var = g0Var.f153371a;
        if (i0.a(i0Var).isSupportNavigationSwipeBack()) {
            i0.a(i0Var).getSwipeBackLayout().setEnableGesture(true);
        }
        i0.a(i0Var).T7();
        i0.a(i0Var).W7();
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        GLTwistRoateCardsView gLTwistRoateCardsView = i0Var.f153379c;
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (gLTwistRoateCardsView != null) {
            FrameLayout frameLayout = (FrameLayout) i0.a(i0Var).findViewById(R.id.m7g);
            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            GLTwistRoateCardsView gLTwistRoateCardsView2 = i0Var.f153379c;
            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            frameLayout.removeView(gLTwistRoateCardsView2);
        }
        if (i0.c(i0Var) != null) {
            i0.c(i0Var).N();
        }
        SnsMethodCalculate.markEndTimeMs("onEndFlip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$9");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$7$1");
    }
}
