package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ea implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a */
    public final /* synthetic */ fa f155440a;

    public ea(fa faVar) {
        this.f155440a = faVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$1$1");
        com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "onLaunchApp, launchSuccess=" + z16 + ", launchCancel=" + z17, null);
        fa faVar = this.f155440a;
        if (!z16) {
            ka.e(faVar.f155454d);
        }
        com.tencent.mm.pluginsdk.model.app.t4 t4Var = faVar.f155458h;
        if (t4Var != null) {
            t4Var.a(z16, z17);
        }
        SnsMethodCalculate.markEndTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$1$1");
    }
}
