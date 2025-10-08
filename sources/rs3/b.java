package rs3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b implements n {

    /* renamed from: a */
    public final /* synthetic */ f f349203a;

    public b(f fVar) {
        this.f349203a = fVar;
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("onStayToTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
        m2.j("AdHalfScreenLandingPageHelper", "onStayToTop", null);
        f fVar = this.f349203a;
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIA = f.a(fVar);
        snsAdNativeLandingPagesUIA.getClass();
        SnsMethodCalculate.markStartTimeMs("getGlobalFloatBtnsLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        e5 e5Var = snsAdNativeLandingPagesUIA.f157019y2;
        SnsMethodCalculate.markEndTimeMs("getGlobalFloatBtnsLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (e5Var != null && f.a(fVar).L7()) {
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIA2 = f.a(fVar);
            snsAdNativeLandingPagesUIA2.getClass();
            SnsMethodCalculate.markStartTimeMs("getGlobalFloatBtnsLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            e5 e5Var2 = snsAdNativeLandingPagesUIA2.f157019y2;
            SnsMethodCalculate.markEndTimeMs("getGlobalFloatBtnsLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            e5Var2.O();
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIA3 = f.a(fVar);
            snsAdNativeLandingPagesUIA3.getClass();
            SnsMethodCalculate.markStartTimeMs("getGlobalFloatBtnsLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            e5 e5Var3 = snsAdNativeLandingPagesUIA3.f157019y2;
            SnsMethodCalculate.markEndTimeMs("getGlobalFloatBtnsLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            e5Var3.H();
        }
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIA4 = f.a(fVar);
        snsAdNativeLandingPagesUIA4.getClass();
        SnsMethodCalculate.markStartTimeMs("getFloatBarViewWrapper", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = snsAdNativeLandingPagesUIA4.V1;
        SnsMethodCalculate.markEndTimeMs("getFloatBarViewWrapper", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (yVar != null && f.a(fVar).L7()) {
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIA5 = f.a(fVar);
            snsAdNativeLandingPagesUIA5.getClass();
            SnsMethodCalculate.markStartTimeMs("getFloatBarViewWrapper", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar2 = snsAdNativeLandingPagesUIA5.V1;
            SnsMethodCalculate.markEndTimeMs("getFloatBarViewWrapper", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (yVar2.W()) {
                SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIA6 = f.a(fVar);
                snsAdNativeLandingPagesUIA6.getClass();
                SnsMethodCalculate.markStartTimeMs("getFloatBarViewWrapper", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar3 = snsAdNativeLandingPagesUIA6.V1;
                SnsMethodCalculate.markEndTimeMs("getFloatBarViewWrapper", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                yVar3.c0();
                ContentFragment contentFragmentQ7 = f.a(fVar).q7();
                if (contentFragmentQ7 != null) {
                    contentFragmentQ7.f0();
                }
            } else {
                f.a(fVar).l8();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onStayToTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
    }
}
