package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes13.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f153135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f153136e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f153137f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(k3 k3Var, kotlinx.coroutines.q qVar, androidx.lifecycle.y yVar) {
        super(1);
        this.f153135d = k3Var;
        this.f153136e = qVar;
        this.f153137f = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Boolean bool;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1");
        dl.g0 data = (dl.g0) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1");
        kotlin.jvm.internal.o.g(data, "data");
        int i16 = data.f212877a;
        kotlinx.coroutines.q qVar = this.f153136e;
        k3 k3Var = this.f153135d;
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingMusicComponent", "music comp error =  " + data.f212882f + "  " + data.f212883g, null);
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            nt0.i iVarL = k3.L(k3Var);
            if (iVarL != null) {
                iVarL.a();
            }
            bool = Boolean.TRUE;
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1");
        } else if (i16 != 7) {
            bool = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingMusicComponent", "music comp dur =  " + data.f212878b, null);
            int i17 = (int) data.f212878b;
            SnsMethodCalculate.markStartTimeMs("access$setMusicDuration$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            k3Var.S = i17;
            SnsMethodCalculate.markEndTimeMs("access$setMusicDuration$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            SnsMethodCalculate.markStartTimeMs("access$setPrepared$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            k3Var.B = true;
            SnsMethodCalculate.markEndTimeMs("access$setPrepared$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            k3Var.W().c(new f3(k3Var), yt0.c.d(k3.O(k3Var)) != null ? r6.f439339a : 0.0f, g3.f153103d);
            k3Var.W().setProgress(0.0f);
            SeekBarView seekBarViewW = k3Var.W();
            i3 i3Var = new i3(k3Var, this.f153137f);
            seekBarViewW.getClass();
            SnsMethodCalculate.markStartTimeMs("initDragControl", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            seekBarViewW.pointView.setOnTouchListener(new hv3.f(seekBarViewW, i3Var));
            SnsMethodCalculate.markEndTimeMs("initDragControl", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            Result.Companion companion2 = Result.INSTANCE;
            bool = Boolean.TRUE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(bool));
            k3Var.T().setShowLoading(false);
            k3Var.U().b();
            nt0.i iVarL2 = k3.L(k3Var);
            if (iVarL2 != null) {
                SnsMethodCalculate.markStartTimeMs("getAudioRespond", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
                nt0.g gVar = k3Var.K;
                SnsMethodCalculate.markEndTimeMs("getAudioRespond", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
                iVarL2.c(gVar);
            }
            SnsMethodCalculate.markStartTimeMs("access$getPlayCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            int i18 = k3Var.P;
            SnsMethodCalculate.markEndTimeMs("access$getPlayCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            SnsMethodCalculate.markStartTimeMs("access$setPlayCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            k3Var.P = i18 + 1;
            SnsMethodCalculate.markEndTimeMs("access$setPlayCount$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1");
        return bool;
    }
}
