package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class y2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f153265d;

    public y2(k3 k3Var) {
        this.f153265d = k3Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initControlFlow$1$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initControlFlow$1$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingMusicComponent", "userControlFlow called " + iIntValue, null);
        SnsMethodCalculate.markStartTimeMs("access$isPrepared$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        k3 k3Var = this.f153265d;
        boolean z16 = k3Var.B;
        SnsMethodCalculate.markEndTimeMs("access$isPrepared$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        Object obj2 = oh5.f0.f319900a;
        if (!z16) {
            if (iIntValue == 2) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Sns.AdLandingMusicComponent", "userControlFlow called ACTION_PAUSE but not prepared!", null);
                SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initControlFlow$1$1");
            } else {
                Object objP = k3.P(k3Var, continuation);
                if (objP == uh5.a.f373049d) {
                    SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initControlFlow$1$1");
                    obj2 = objP;
                }
            }
            SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initControlFlow$1$1");
            return obj2;
        }
        k3Var.T().setShowLoading(false);
        if (iIntValue == 1) {
            String strO = k3.O(k3Var);
            dl.f0 f0Var = new dl.f0();
            dl.d0 d0Var = f0Var.f212764a;
            d0Var.f212527a = 1;
            d0Var.f212528b = strO;
            d0Var.f212531e = null;
            v93.c.a(f0Var);
            boolean z17 = f0Var.f212765b.f212667a;
            k3Var.U().b();
            k3Var.W().setRefreshing(true);
            k3Var.T().setState(1);
            Context contextN = k3.N(k3Var);
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = contextN instanceof SnsAdNativeLandingPagesUI ? (SnsAdNativeLandingPagesUI) contextN : null;
            if (snsAdNativeLandingPagesUI != null) {
                snsAdNativeLandingPagesUI.C2 = true;
            }
            Context contextN2 = k3.N(k3Var);
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI2 = contextN2 instanceof SnsAdNativeLandingPagesUI ? (SnsAdNativeLandingPagesUI) contextN2 : null;
            if (snsAdNativeLandingPagesUI2 != null) {
                snsAdNativeLandingPagesUI2.D2 = k3.O(k3Var);
            }
            k3.Q(k3Var);
            nt0.i iVarL = k3.L(k3Var);
            if (iVarL != null) {
                SnsMethodCalculate.markStartTimeMs("getAudioRespond", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
                nt0.g gVar = k3Var.K;
                SnsMethodCalculate.markEndTimeMs("getAudioRespond", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
                iVarL.c(gVar);
            }
            SnsMethodCalculate.markStartTimeMs("access$getPlayCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            int i16 = k3Var.P;
            SnsMethodCalculate.markEndTimeMs("access$getPlayCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            SnsMethodCalculate.markStartTimeMs("access$setPlayCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            k3Var.P = i16 + 1;
            SnsMethodCalculate.markEndTimeMs("access$setPlayCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        } else {
            yt0.c.e(k3.O(k3Var));
            k3Var.U().a();
            k3Var.W().setRefreshing(false);
            k3Var.T().setState(0);
            Context contextN3 = k3.N(k3Var);
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI3 = contextN3 instanceof SnsAdNativeLandingPagesUI ? (SnsAdNativeLandingPagesUI) contextN3 : null;
            if (kotlin.jvm.internal.o.b(snsAdNativeLandingPagesUI3 != null ? snsAdNativeLandingPagesUI3.D2 : null, k3.O(k3Var))) {
                snsAdNativeLandingPagesUI3.C2 = false;
            }
            nt0.i iVarL2 = k3.L(k3Var);
            if (iVarL2 != null) {
                iVarL2.b(false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initControlFlow$1$1");
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initControlFlow$1$1");
        return obj2;
    }
}
