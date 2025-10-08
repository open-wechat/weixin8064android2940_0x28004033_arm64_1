package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fc implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f158563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f158564b;

    public fc(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI, boolean z16) {
        this.f158564b = snsAdNativeLandingPagesUI;
        this.f158563a = z16;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$33");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$33");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$33");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f158564b;
        snsAdNativeLandingPagesUI.k8(false);
        if (this.f158563a) {
            SnsMethodCalculate.markStartTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k2 k2Var = snsAdNativeLandingPagesUI.f156966f3;
            SnsMethodCalculate.markEndTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (k2Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k2 k2Var2 = snsAdNativeLandingPagesUI.f156966f3;
                SnsMethodCalculate.markEndTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                k2Var2.a();
            }
            SnsMethodCalculate.markStartTimeMs("access$7000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            com.tencent.mm.ui.widget.dialog.r3 r3Var = snsAdNativeLandingPagesUI.f156969g3;
            SnsMethodCalculate.markEndTimeMs("access$7000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (r3Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$7000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = snsAdNativeLandingPagesUI.f156969g3;
                SnsMethodCalculate.markEndTimeMs("access$7000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                r3Var2.dismiss();
                SnsMethodCalculate.markStartTimeMs("access$7002", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                snsAdNativeLandingPagesUI.f156969g3 = null;
                SnsMethodCalculate.markEndTimeMs("access$7002", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$33");
    }
}
