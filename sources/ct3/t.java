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
import pr3.h1;
import pr3.m0;

/* loaded from: classes4.dex */
public final class t implements jy3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdHalfScreenPageUI f205933a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f205934b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f205935c;

    public t(AdHalfScreenPageUI adHalfScreenPageUI, FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f205933a = adHalfScreenPageUI;
        this.f205934b = frameLayout;
        this.f205935c = frameLayout2;
    }

    @Override // jy3.c
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$2");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205933a;
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutQ6 = AdHalfScreenPageUI.Q6(adHalfScreenPageUI);
        if (halfScreenScrollableFrameLayoutQ6 != null) {
            halfScreenScrollableFrameLayoutQ6.setAlpha(f16);
        }
        m0 m0VarM6 = AdHalfScreenPageUI.M6(adHalfScreenPageUI);
        SnsMethodCalculate.markStartTimeMs("doMultipleMaterialExpandAnimation$default", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        m0VarM6.c(f16, null);
        SnsMethodCalculate.markEndTimeMs("doMultipleMaterialExpandAnimation$default", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$2");
    }

    @Override // jy3.c
    public void onAnimationEnd() {
        SwipeBackLayout swipeBackLayout;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$2");
        int i16 = AdHalfScreenPageUI.S;
        SnsMethodCalculate.markStartTimeMs("access$setAlreadyExpend$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205933a;
        adHalfScreenPageUI.D = false;
        SnsMethodCalculate.markEndTimeMs("access$setAlreadyExpend$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI");
        FrameLayout frameLayout = this.f205934b;
        frameLayout.setAlpha(1.0f);
        y0.h(frameLayout);
        FrameLayout frameLayoutN6 = AdHalfScreenPageUI.N6(adHalfScreenPageUI);
        if (frameLayoutN6 != null) {
            frameLayoutN6.setVisibility(8);
        }
        h1 h1VarG = AdHalfScreenPageUI.R6(adHalfScreenPageUI).g();
        h1 h1Var = h1.f330267e;
        FrameLayout frameLayout2 = this.f205935c;
        if (h1VarG == h1Var) {
            y0.b(frameLayout2, frameLayout, 1);
        } else {
            y0.b(frameLayout2, frameLayout, 0);
        }
        m0 m0VarM6 = AdHalfScreenPageUI.M6(adHalfScreenPageUI);
        AppCompatActivity context = adHalfScreenPageUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Drawable drawableD = m0VarM6.d(context, true);
        if (drawableD != null) {
            adHalfScreenPageUI.updateBackBtn(drawableD);
        }
        AdHalfScreenPageUI.V6(adHalfScreenPageUI, false);
        if (adHalfScreenPageUI.isSupportNavigationSwipeBack() && (swipeBackLayout = adHalfScreenPageUI.getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(true);
        }
        m2.j("AdHalfScreenPageUI", "sns shrink anim end", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$2");
    }

    @Override // jy3.c
    public void onAnimationStart() {
        SwipeBackLayout swipeBackLayout;
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$2");
        AdHalfScreenPageUI adHalfScreenPageUI = this.f205933a;
        AdHalfScreenPageUI.V6(adHalfScreenPageUI, true);
        if (adHalfScreenPageUI.isSupportNavigationSwipeBack() && (swipeBackLayout = adHalfScreenPageUI.getSwipeBackLayout()) != null) {
            swipeBackLayout.setEnableGesture(false);
        }
        m2.j("AdHalfScreenPageUI", "sns shrink anim start", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$tryPlayExpandOrShrinkAnimation$2");
    }
}
