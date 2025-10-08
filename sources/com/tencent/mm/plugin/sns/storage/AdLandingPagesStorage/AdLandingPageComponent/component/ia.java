package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ia implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a */
    public final /* synthetic */ ja f155537a;

    public ia(ja jaVar) {
        this.f155537a = jaVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$3$1");
        com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "onLaunchApp, default, launchSuccess=" + z16 + ", launchCancel=" + z17, null);
        ja jaVar = this.f155537a;
        if (!z16) {
            ka.e(jaVar.f155555d);
        }
        com.tencent.mm.pluginsdk.model.app.t4 t4Var = jaVar.f155559h;
        if (t4Var != null) {
            t4Var.a(z16, z17);
        }
        SnsMethodCalculate.markEndTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$3$1");
    }
}
