package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ga implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a */
    public final /* synthetic */ ha f155485a;

    public ga(ha haVar) {
        this.f155485a = haVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$2$1");
        ha haVar = this.f155485a;
        if (!z16) {
            ka.e(haVar.f155506d);
        }
        com.tencent.mm.pluginsdk.model.app.t4 t4Var = haVar.f155510h;
        if (t4Var != null) {
            t4Var.a(z16, z17);
        }
        SnsMethodCalculate.markEndTimeMs("onLaunchApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$2$1");
    }
}
