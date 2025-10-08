package ct3;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import bv3.y0;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import pr3.m0;

/* loaded from: classes4.dex */
public final class s implements jy3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f205931a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205932b;

    public s(FrameLayout frameLayout, AdHalfScreenPageUI adHalfScreenPageUI) {
        this.f205931a = frameLayout;
        this.f205932b = adHalfScreenPageUI;
    }

    @Override // jy3.c
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$1");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205932b;
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutQ6 = AdHalfScreenPageUI.Q6(adHalfScreenPageUI);
        if (halfScreenScrollableFrameLayoutQ6 != null) {
            halfScreenScrollableFrameLayoutQ6.setAlpha(f16);
        }
        m0 m0VarM6 = AdHalfScreenPageUI.M6(adHalfScreenPageUI);
        SnsMethodCalculate.markStartTimeMs("doMultipleMaterialExpandAnimation$default", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        m0VarM6.c(f16, null);
        SnsMethodCalculate.markEndTimeMs("doMultipleMaterialExpandAnimation$default", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$1");
    }

    @Override // jy3.c
    public void onAnimationEnd() {
        SwipeBackLayout swipeBackLayout;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$1");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205932b;
        m0 m0VarM6 = AdHalfScreenPageUI.M6(adHalfScreenPageUI);
        AppCompatActivity context = adHalfScreenPageUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Drawable drawableD = m0VarM6.d(context, false);
        if (drawableD != null) {
            adHalfScreenPageUI.updateBackBtn(drawableD);
        }
        SnsMethodCalculate.markStartTimeMs("access$setAlreadyExpend$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        adHalfScreenPageUI.D = true;
        SnsMethodCalculate.markEndTimeMs("access$setAlreadyExpend$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        AdHalfScreenPageUI.V6(adHalfScreenPageUI, false);
        if (adHalfScreenPageUI.isSupportNavigationSwipeBack() && (swipeBackLayout = adHalfScreenPageUI.getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(true);
        }
        m2.j("AdHalfScreenPageUI", "sns expand anim end", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$1");
    }

    @Override // jy3.c
    public void onAnimationStart() {
        SwipeBackLayout swipeBackLayout;
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$1");
        FrameLayout frameLayout = this.f205931a;
        y0.h(frameLayout);
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205932b;
        y0.b(AdHalfScreenPageUI.N6(adHalfScreenPageUI), frameLayout, 0);
        FrameLayout frameLayoutN6 = AdHalfScreenPageUI.N6(adHalfScreenPageUI);
        if (frameLayoutN6 != null) {
            frameLayoutN6.setVisibility(0);
        }
        AdHalfScreenPageUI.V6(adHalfScreenPageUI, true);
        if (adHalfScreenPageUI.isSupportNavigationSwipeBack() && (swipeBackLayout = adHalfScreenPageUI.getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(false);
        }
        m2.j("AdHalfScreenPageUI", "sns expand anim start", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$1");
    }
}
