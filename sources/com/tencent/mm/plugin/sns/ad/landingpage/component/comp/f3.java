package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f153079d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(k3 k3Var) {
        super(0);
        this.f153079d = k3Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$1");
        k3 k3Var = this.f153079d;
        yt0.d dVarD = yt0.c.d(k3.O(k3Var));
        int i16 = dVarD != null ? dVarD.f439340b : 0;
        SnsMethodCalculate.markStartTimeMs("access$getMaxPlayTime$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        int i17 = k3Var.R;
        SnsMethodCalculate.markEndTimeMs("access$getMaxPlayTime$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        int iMax = Math.max(i17, i16);
        SnsMethodCalculate.markStartTimeMs("access$setMaxPlayTime$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        k3Var.R = iMax;
        SnsMethodCalculate.markEndTimeMs("access$setMaxPlayTime$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        Float fValueOf = Float.valueOf(i16);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$1");
        return fValueOf;
    }
}
