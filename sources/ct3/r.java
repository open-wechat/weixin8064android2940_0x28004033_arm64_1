package ct3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMViewPager;
import pr3.h1;

/* loaded from: classes4.dex */
public final class r implements jy3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f205928a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205929b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f205930c;

    public r(ViewGroup viewGroup, AdHalfScreenPageUI adHalfScreenPageUI, View view) {
        this.f205928a = viewGroup;
        this.f205929b = adHalfScreenPageUI;
        this.f205930c = view;
    }

    @Override // jy3.c
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExitAnimation$1");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205929b;
        View viewS6 = AdHalfScreenPageUI.S6(adHalfScreenPageUI);
        if (viewS6 != null) {
            viewS6.setBackgroundColor(x3.b.c(adHalfScreenPageUI.getResources().getColor(R.color.f35550f3), adHalfScreenPageUI.getResources().getColor(R.color.a9e), f16));
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExitAnimation$1");
    }

    @Override // jy3.c
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExitAnimation$1");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205929b;
        AdHalfScreenPageUI.V6(adHalfScreenPageUI, false);
        m2.j("AdHalfScreenPageUI", "sns exit anim end", null);
        adHalfScreenPageUI.finish();
        adHalfScreenPageUI.overridePendingTransition(0, 0);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExitAnimation$1");
    }

    @Override // jy3.c
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExitAnimation$1");
        this.f205928a.setAlpha(0.0f);
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205929b;
        if (AdHalfScreenPageUI.R6(adHalfScreenPageUI).g() == h1.f330267e) {
            FrameLayout frameLayoutT6 = AdHalfScreenPageUI.T6(adHalfScreenPageUI);
            if (frameLayoutT6 != null) {
                frameLayoutT6.setAlpha(0.0f);
            }
            SnsMethodCalculate.markStartTimeMs("access$getViewPagerContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            FrameLayout frameLayout = adHalfScreenPageUI.f153440h;
            SnsMethodCalculate.markEndTimeMs("access$getViewPagerContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            if (frameLayout != null) {
                frameLayout.setAlpha(0.0f);
            }
            SnsMethodCalculate.markStartTimeMs("access$getViewPager$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            MMViewPager mMViewPager = adHalfScreenPageUI.f153441i;
            SnsMethodCalculate.markEndTimeMs("access$getViewPager$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
            if (mMViewPager != null) {
                mMViewPager.setAlpha(0.0f);
            }
        }
        View view = this.f205930c;
        y0.h(view);
        y0.b(AdHalfScreenPageUI.N6(adHalfScreenPageUI), view, 0);
        FrameLayout frameLayoutN6 = AdHalfScreenPageUI.N6(adHalfScreenPageUI);
        if (frameLayoutN6 != null) {
            frameLayoutN6.setVisibility(0);
        }
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutQ6 = AdHalfScreenPageUI.Q6(adHalfScreenPageUI);
        if (halfScreenScrollableFrameLayoutQ6 != null) {
            halfScreenScrollableFrameLayoutQ6.setAlpha(0.0f);
        }
        AdHalfScreenPageUI.V6(adHalfScreenPageUI, true);
        m2.j("AdHalfScreenPageUI", "sns exit anim start", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExitAnimation$1");
    }
}
