package ct3;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;

/* loaded from: classes4.dex */
public final class f0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScrollableFrameLayout f205910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HalfScreenVangoghPageUI f205911e;

    public f0(ScrollableFrameLayout scrollableFrameLayout, HalfScreenVangoghPageUI halfScreenVangoghPageUI) {
        this.f205910d = scrollableFrameLayout;
        this.f205911e = halfScreenVangoghPageUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ScrollableFrameLayout scrollableFrameLayout = this.f205910d;
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$requestLayoutSpaceHeightIfNeed$1");
        try {
            ViewTreeObserver viewTreeObserver = scrollableFrameLayout.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        } catch (IllegalStateException e16) {
            m2.e("SnsAd.HalfScreenVangogh", "remove an OnGlobalLayoutListener exception, message is " + e16.getMessage() + ' ', null);
        }
        HalfScreenVangoghPageUI halfScreenVangoghPageUI = this.f205911e;
        int iC = nk.c(halfScreenVangoghPageUI);
        m2.j("SnsAd.HalfScreenVangogh", "OnGlobalLayoutListener:: the new naviHeight is " + iC, null);
        x xVarM6 = HalfScreenVangoghPageUI.M6(halfScreenVangoghPageUI);
        xVarM6.getClass();
        SnsMethodCalculate.markStartTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        int i16 = xVarM6.f205942d;
        SnsMethodCalculate.markEndTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        if (i16 != iC) {
            x xVarM62 = HalfScreenVangoghPageUI.M6(halfScreenVangoghPageUI);
            xVarM62.getClass();
            SnsMethodCalculate.markStartTimeMs("setNavigationBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            xVarM62.f205942d = iC;
            SnsMethodCalculate.markEndTimeMs("setNavigationBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            SnsMethodCalculate.markStartTimeMs("onNavigationBarVisibleChanged$default", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            halfScreenVangoghPageUI.R6(false);
            SnsMethodCalculate.markEndTimeMs("onNavigationBarVisibleChanged$default", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        }
        x xVarM63 = HalfScreenVangoghPageUI.M6(halfScreenVangoghPageUI);
        xVarM63.getClass();
        SnsMethodCalculate.markStartTimeMs("getVisibleContentHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        int i17 = xVarM63.f205943e;
        SnsMethodCalculate.markEndTimeMs("getVisibleContentHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        scrollableFrameLayout.l(i17);
        SnsMethodCalculate.markStartTimeMs("access$setContentHasShown$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        halfScreenVangoghPageUI.f153462i = true;
        SnsMethodCalculate.markEndTimeMs("access$setContentHasShown$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$requestLayoutSpaceHeightIfNeed$1");
    }
}
