package com.tencent.mm.plugin.sns.ad.widget.adpag;

import android.os.Handler;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import nr3.f0;
import pw3.x0;

/* loaded from: classes4.dex */
public final class l implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ y f153578d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f153579e;

    public l(y yVar, SnsInfo snsInfo) {
        this.f153578d = yVar;
        this.f153579e = snsInfo;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        long j16;
        z zVar;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1$1");
        f0 f0Var = (f0) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1$1");
        y yVar = this.f153578d;
        String strJ = yVar.j();
        StringBuilder sb6 = new StringBuilder("interactType is ");
        sb6.append(f0Var);
        sb6.append(", model snsId is ");
        SnsInfo snsInfo = this.f153579e;
        sb6.append(snsInfo.getSnsId());
        sb6.append(", snsIdStr is ");
        sb6.append(x0.t0(snsInfo.field_snsId));
        sb6.append(", mInPAGPlayingPeriod is ");
        SnsMethodCalculate.markStartTimeMs("access$getMInPAGPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        boolean z16 = yVar.f153608y;
        SnsMethodCalculate.markEndTimeMs("access$getMInPAGPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        sb6.append(z16);
        m2.j(strJ, sb6.toString(), null);
        if (f0Var == f0.f313624p) {
            SnsMethodCalculate.markStartTimeMs("access$getMInPAGPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
            boolean z17 = yVar.f153608y;
            SnsMethodCalculate.markEndTimeMs("access$getMInPAGPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
            if (!z17) {
                SnsMethodCalculate.markStartTimeMs("access$setMInPAGPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                yVar.f153608y = true;
                SnsMethodCalculate.markEndTimeMs("access$setMInPAGPlayingPeriod$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                SnsMethodCalculate.markStartTimeMs("access$getMUIHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                Handler handler = yVar.f153607x;
                SnsMethodCalculate.markEndTimeMs("access$getMUIHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                k kVar = new k(yVar);
                a aVarX = y.x(yVar);
                if (aVarX == null || (zVar = aVarX.f153564d) == null) {
                    j16 = 2000;
                } else {
                    SnsMethodCalculate.markStartTimeMs("getStartDelayTime", "com.tencent.mm.plugin.sns.ad.widget.adpag.AnimationPagInfo");
                    j16 = zVar.f153611g;
                    SnsMethodCalculate.markEndTimeMs("getStartDelayTime", "com.tencent.mm.plugin.sns.ad.widget.adpag.AnimationPagInfo");
                }
                handler.postDelayed(kVar, j16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1$1");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1$1");
        return f0Var2;
    }
}
