package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f153218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(k3 k3Var) {
        super(1);
        this.f153218d = k3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initAudioListener$1");
        dl.g0 it = (dl.g0) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initAudioListener$1");
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.f212877a;
        k3 k3Var = this.f153218d;
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingMusicComponent", "error occur! " + it.f212883g + ' ' + it.f212882f, null);
            if (k3Var.Z()) {
                SnsMethodCalculate.markStartTimeMs("getSnsAdNativeLandingPagesUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
                SnsMethodCalculate.markEndTimeMs("getSnsAdNativeLandingPagesUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
                SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = k3Var.f153143J;
                if (snsAdNativeLandingPagesUI != null) {
                    snsAdNativeLandingPagesUI.C2 = false;
                }
            }
            k3Var.W().setRefreshing(false);
            k3Var.W().setProgress(0.0f);
            k3Var.T().setShowLoading(false);
            k3Var.T().setState(0);
            SnsMethodCalculate.markStartTimeMs("access$setPrepared$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            k3Var.B = false;
            SnsMethodCalculate.markEndTimeMs("access$setPrepared$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        }
        if (it.f212877a == 5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingMusicComponent", "completed", null);
            SnsMethodCalculate.markStartTimeMs("access$getPlayCompletedCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            int i17 = k3Var.Q;
            SnsMethodCalculate.markEndTimeMs("access$getPlayCompletedCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            SnsMethodCalculate.markStartTimeMs("access$setPlayCompletedCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            k3Var.Q = i17 + 1;
            SnsMethodCalculate.markEndTimeMs("access$setPlayCompletedCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            yt0.b bVar = new yt0.b();
            bVar.f439313a = k3.O(k3Var);
            bVar.f439319g = true;
            SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            js3.a0 a0Var = k3Var.f153145t;
            if (a0Var == null || (str = a0Var.G) == null) {
                str = "";
            }
            bVar.f439314b = str;
            bVar.f439320h = false;
            yt0.c.g(bVar);
        }
        Boolean bool = Boolean.FALSE;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initAudioListener$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initAudioListener$1");
        return bool;
    }
}
