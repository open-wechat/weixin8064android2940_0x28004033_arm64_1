package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f155481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h8 f155482e;

    public g8(h8 h8Var, long j16) {
        this.f155482e = h8Var;
        this.f155481d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3$3");
        h8 h8Var = this.f155482e;
        h8Var.f155503a.f155525s.k();
        h8Var.f155503a.f155525s.d();
        String str = h8Var.f155503a.L().sphereImageUrl;
        if (!wx3.v.c(str, "scene_ad_landing")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "do shoot", null);
            wx3.v.f(h8Var.f155503a.f155525s, str, "scene_ad_landing");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "enable sensor after shoot", null);
        h8Var.f155503a.f155525s.setSensorEnabled(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "enable touch, delay=" + this.f155481d, null);
        h8Var.f155503a.f155525s.setTouchEnabled(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3$3");
    }
}
