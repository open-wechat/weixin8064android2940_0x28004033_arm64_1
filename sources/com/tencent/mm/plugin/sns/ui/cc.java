package com.tencent.mm.plugin.sns.ui;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class cc implements com.tencent.mm.ui.s0 {

    /* renamed from: a */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f158302a;

    public cc(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f158302a = snsAdNativeLandingPagesUI;
    }

    public void a(boolean z16) {
        ViewGroup.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("onKeyboardStateChanged", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$30");
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$6702", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f158302a;
        snsAdNativeLandingPagesUI.X1 = z16;
        SnsMethodCalculate.markEndTimeMs("access$6702", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str = snsAdNativeLandingPagesUI.f156961e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onKeyboardStateChanged, visiable=" + z16, null);
        snsAdNativeLandingPagesUI.l8();
        if (SnsAdNativeLandingPagesUI.V6(snsAdNativeLandingPagesUI) && z16) {
            if (SnsAdNativeLandingPagesUI.W6(snsAdNativeLandingPagesUI) != null) {
                rs3.f fVarW6 = SnsAdNativeLandingPagesUI.W6(snsAdNativeLandingPagesUI);
                fVarW6.getClass();
                SnsMethodCalculate.markStartTimeMs("slideToTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
                fVarW6.f349208b.e();
                SnsMethodCalculate.markEndTimeMs("slideToTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
            } else {
                com.tencent.mm.sdk.platformtools.m2.e(str, "AdHalfScreenLandingPageHelper==null", null);
            }
        }
        if (SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI) != null && SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).W()) {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVarQ6 = SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI);
            yVarQ6.getClass();
            SnsMethodCalculate.markStartTimeMs("isFinishing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            boolean z17 = yVarQ6.F;
            SnsMethodCalculate.markEndTimeMs("isFinishing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            if (!z17) {
                if (z16 && SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).Y()) {
                    SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).U();
                } else if (!z16) {
                    if (!snsAdNativeLandingPagesUI.L7()) {
                        SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).b0();
                    } else if (SnsAdNativeLandingPagesUI.W6(snsAdNativeLandingPagesUI) != null && SnsAdNativeLandingPagesUI.W6(snsAdNativeLandingPagesUI).b()) {
                        SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).b0();
                    }
                }
            }
        }
        if (SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI) != null) {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVarQ62 = SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI);
            yVarQ62.getClass();
            SnsMethodCalculate.markStartTimeMs("isForJs134", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            boolean z18 = yVarQ62.H && !yVarQ62.E;
            SnsMethodCalculate.markEndTimeMs("isForJs134", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            if (z18) {
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVarQ63 = SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI);
                yVarQ63.getClass();
                SnsMethodCalculate.markStartTimeMs("isFinishing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                boolean z19 = yVarQ63.F;
                SnsMethodCalculate.markEndTimeMs("isFinishing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                if (!z19) {
                    if (z16 && SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).Y()) {
                        SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).U();
                    } else if (!z16) {
                        if (!snsAdNativeLandingPagesUI.L7()) {
                            SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).b0();
                        } else if (SnsAdNativeLandingPagesUI.W6(snsAdNativeLandingPagesUI) != null && SnsAdNativeLandingPagesUI.W6(snsAdNativeLandingPagesUI).b()) {
                            SnsAdNativeLandingPagesUI.Q6(snsAdNativeLandingPagesUI).b0();
                        }
                    }
                }
            }
        }
        if (SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI) != null && (layoutParams = SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI).getLayoutParams()) != null) {
            int i16 = layoutParams.height;
            SnsMethodCalculate.markStartTimeMs("access$5600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            androidx.lifecycle.j0 j0Var = snsAdNativeLandingPagesUI.B2;
            SnsMethodCalculate.markEndTimeMs("access$5600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            j0Var.setValue(Integer.valueOf(i16));
        }
        SnsMethodCalculate.markEndTimeMs("onKeyboardStateChanged", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$30");
    }
}
