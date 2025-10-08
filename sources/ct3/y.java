package ct3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import g4.n0;
import g4.o1;
import g4.v2;

/* loaded from: classes4.dex */
public final class y implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HalfScreenVangoghPageUI f205945a;

    public y(HalfScreenVangoghPageUI halfScreenVangoghPageUI) {
        this.f205945a = halfScreenVangoghPageUI;
    }

    @Override // g4.n0
    public final v2 a(View v16, v2 insets) {
        SnsMethodCalculate.markStartTimeMs("onApplyWindowInsets", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$applyWindowInsetsWatch$1$1");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        int i16 = HalfScreenVangoghPageUI.f153457o;
        SnsMethodCalculate.markStartTimeMs("access$getContentHasShown$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        HalfScreenVangoghPageUI halfScreenVangoghPageUI = this.f205945a;
        boolean z16 = halfScreenVangoghPageUI.f153462i;
        SnsMethodCalculate.markEndTimeMs("access$getContentHasShown$p", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
        if (z16) {
            x xVarM6 = HalfScreenVangoghPageUI.M6(halfScreenVangoghPageUI);
            xVarM6.getClass();
            SnsMethodCalculate.markStartTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            int i17 = xVarM6.f205942d;
            SnsMethodCalculate.markEndTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            if (i17 != insets.b()) {
                x xVarM62 = HalfScreenVangoghPageUI.M6(halfScreenVangoghPageUI);
                int iB = insets.b();
                xVarM62.getClass();
                SnsMethodCalculate.markStartTimeMs("setNavigationBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
                xVarM62.f205942d = iB;
                SnsMethodCalculate.markEndTimeMs("setNavigationBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
                SnsMethodCalculate.markStartTimeMs("access$onNavigationBarVisibleChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
                halfScreenVangoghPageUI.R6(true);
                SnsMethodCalculate.markEndTimeMs("access$onNavigationBarVisibleChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
                m2.j("SnsAd.HalfScreenVangogh", "doWindowInsetsWatch contentSizeAttr is " + HalfScreenVangoghPageUI.M6(halfScreenVangoghPageUI), null);
                HalfScreenVangoghPageUI.K6(halfScreenVangoghPageUI);
            }
        }
        v2 v2VarI = o1.i(v16, insets);
        SnsMethodCalculate.markEndTimeMs("onApplyWindowInsets", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$applyWindowInsetsWatch$1$1");
        return v2VarI;
    }
}
