package com.tencent.mm.plugin.sns.ad.widget.adpag;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.m0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.n0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import kotlinx.coroutines.flow.p2;
import nr3.z2;
import pw3.x0;
import s65.v1;

/* loaded from: classes4.dex */
public final class r implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f153589d;

    public r(y yVar) {
        this.f153589d = yVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGViewListener$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGViewListener$1");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGViewListener$1");
        y yVar = this.f153589d;
        if (mMPAGView != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMPAGFlushListener$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
            p pVar = yVar.G;
            SnsMethodCalculate.markEndTimeMs("access$getMPAGFlushListener$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
            mMPAGView.b(pVar);
        }
        m2.j(yVar.j(), "PAG onAnimationStart", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGViewListener$1");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGViewListener$1");
        SnsMethodCalculate.markStartTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        y yVar = this.f153589d;
        SnsInfo snsInfo = yVar.C;
        SnsMethodCalculate.markEndTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        long j16 = snsInfo != null ? snsInfo.field_snsId : 0L;
        m2.j(yVar.j(), "PAG onAnimationEnd, snsId is " + j16, null);
        ObjectAnimator objectAnimatorA = m0.f153407a.a(y.A(yVar), new n0(0.66f, 0.0f, 0.32f, 1.0f, 700L), 1.0f, 0.0f);
        if (objectAnimatorA != null) {
            objectAnimatorA.addListener(new q(yVar));
        }
        if (objectAnimatorA != null) {
            objectAnimatorA.start();
        }
        z2 z2Var = z2.f313937a;
        SnsMethodCalculate.markStartTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        SnsInfo snsInfo2 = yVar.C;
        SnsMethodCalculate.markEndTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        SnsMethodCalculate.markStartTimeMs("onAdBreakFramePAGPlayEnd", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        StringBuilder sb6 = new StringBuilder("onAdPAGPlayEnd() called with: snsInfo = ");
        sb6.append(snsInfo2);
        sb6.append(", model snsId is ");
        sb6.append(snsInfo2 != null ? snsInfo2.getSnsId() : null);
        sb6.append(", snsIdStr is ");
        sb6.append(x0.t0(snsInfo2 != null ? snsInfo2.field_snsId : 0L));
        m2.j("AdInteractHelper", sb6.toString(), null);
        ((p2) z2.f313947k).e(snsInfo2);
        SnsMethodCalculate.markEndTimeMs("onAdBreakFramePAGPlayEnd", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGViewListener$1");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGViewListener$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGViewListener$1");
    }
}
