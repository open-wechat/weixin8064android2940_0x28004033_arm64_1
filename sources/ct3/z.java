package ct3;

import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z implements rs3.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HalfScreenVangoghPageUI f205946a;

    public z(HalfScreenVangoghPageUI halfScreenVangoghPageUI) {
        this.f205946a = halfScreenVangoghPageUI;
    }

    @Override // rs3.t
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onWholeScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
        int i16 = HalfScreenVangoghPageUI.f153457o;
        SnsMethodCalculate.markStartTimeMs("access$notifyEventToFront", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        this.f205946a.Q6("onHalfScreenDidDragToTop");
        SnsMethodCalculate.markEndTimeMs("access$notifyEventToFront", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("onWholeScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
    }

    @Override // rs3.t
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onTranslationY", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
        HalfScreenVangoghPageUI halfScreenVangoghPageUI = this.f205946a;
        if (halfScreenVangoghPageUI.v4().u()) {
            SnsMethodCalculate.markEndTimeMs("onTranslationY", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$notifyFinderVideoPercent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        halfScreenVangoghPageUI.getClass();
        SnsMethodCalculate.markStartTimeMs("notifyFinderVideoPercent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        ScrollableFrameLayout scrollableFrameLayout = halfScreenVangoghPageUI.f153460g;
        if (scrollableFrameLayout == null) {
            SnsMethodCalculate.markEndTimeMs("notifyFinderVideoPercent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        } else {
            float height = scrollableFrameLayout.getHeight() - scrollableFrameLayout.getSpaceHolderHeight();
            float f17 = 0.0f;
            if (f16 >= 0.0d) {
                if (!(height == 0.0f)) {
                    f17 = f16 / height;
                }
            }
            rs3.i.c(f17);
            SnsMethodCalculate.markEndTimeMs("notifyFinderVideoPercent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        }
        SnsMethodCalculate.markEndTimeMs("access$notifyFinderVideoPercent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        SnsMethodCalculate.markEndTimeMs("onTranslationY", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
    }

    @Override // rs3.t
    public void c(rs3.o type) {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
        kotlin.jvm.internal.o.g(type, "type");
        rs3.o oVar = rs3.o.f349227f;
        HalfScreenVangoghPageUI halfScreenVangoghPageUI = this.f205946a;
        if (type == oVar) {
            if (!halfScreenVangoghPageUI.v4().u()) {
                rs3.i.c(0.0f);
                rs3.i.b(true, false);
            }
            SnsMethodCalculate.markStartTimeMs("access$doAntiAbuseJudgementAfterOpen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            SnsMethodCalculate.markStartTimeMs("doAntiAbuseJudgementAfterOpen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            if (halfScreenVangoghPageUI.v4().D().length() == 0) {
                str = "onAnimationEnd";
                str2 = "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1";
            } else {
                qs3.a0 a0Var = qs3.a0.f339527a;
                String strA = fs3.h.a(halfScreenVangoghPageUI.v4());
                int iL = halfScreenVangoghPageUI.v4().l();
                String strA2 = halfScreenVangoghPageUI.v4().a();
                if (strA2 == null) {
                    strA2 = "";
                }
                String str3 = strA2;
                String strD = halfScreenVangoghPageUI.v4().D();
                qs3.l lVarV4 = halfScreenVangoghPageUI.v4();
                lVarV4.getClass();
                SnsMethodCalculate.markStartTimeMs("getLocalCacheTime", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
                str = "onAnimationEnd";
                str2 = "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1";
                long j16 = lVarV4.M;
                SnsMethodCalculate.markEndTimeMs("getLocalCacheTime", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
                a0Var.a(strA, iL, str3, strD, j16, new d0(halfScreenVangoghPageUI), new e0(halfScreenVangoghPageUI));
            }
            SnsMethodCalculate.markEndTimeMs("doAntiAbuseJudgementAfterOpen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            SnsMethodCalculate.markEndTimeMs("access$doAntiAbuseJudgementAfterOpen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        } else {
            str = "onAnimationEnd";
            str2 = "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1";
        }
        if (type == rs3.o.f349225d) {
            if (!halfScreenVangoghPageUI.v4().u()) {
                rs3.i.c(1.0f);
                rs3.i.b(false, false);
            }
            halfScreenVangoghPageUI.finish();
        }
        if (type == rs3.o.f349226e) {
            HalfScreenVangoghPageUI.K6(halfScreenVangoghPageUI);
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    @Override // rs3.t
    public void d(rs3.o type) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
        kotlin.jvm.internal.o.g(type, "type");
        if (this.f205946a.v4().u()) {
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
            return;
        }
        if (type == rs3.o.f349227f) {
            rs3.i.b(true, true);
        }
        if (type == rs3.o.f349225d) {
            rs3.i.b(false, true);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$configHalfScreenContainer$1");
    }
}
