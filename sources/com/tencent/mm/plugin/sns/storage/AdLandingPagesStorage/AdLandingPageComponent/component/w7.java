package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w7 implements com.tencent.mm.pluginsdk.ui.tools.t3 {

    /* renamed from: d */
    public final /* synthetic */ x7 f155872d;

    public w7(x7 x7Var) {
        this.f155872d = x7Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.t3
    public void r(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$OnSeekCompleteCallback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "onSeekComplete is called", null);
        SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ys3.a aVar = this.f155872d.f315112u;
        SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        aVar.a();
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$OnSeekCompleteCallback");
    }
}
