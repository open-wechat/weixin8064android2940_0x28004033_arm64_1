package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AdLivingStreamContainer adLivingStreamContainer) {
        super(0);
        this.f153933d = adLivingStreamContainer;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onFirstFrameRendStartCallback$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onFirstFrameRendStartCallback$1");
        try {
            AdLivingStreamContainer adLivingStreamContainer = this.f153933d;
            int i16 = AdLivingStreamContainer.f153837s1;
            SnsMethodCalculate.markStartTimeMs("access$getOnFirstFrameRendStartFlow$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            h2 h2Var = adLivingStreamContainer.G;
            SnsMethodCalculate.markEndTimeMs("access$getOnFirstFrameRendStartFlow$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            ((p2) h2Var).e(Boolean.TRUE);
            m2.j("MicroMsg.AdLivingStreamContainer", "onFirstFrameRendStartCallback", null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "onFirstFrameRendStartCallback, exp is" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onFirstFrameRendStartCallback$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onFirstFrameRendStartCallback$1");
        return f0Var;
    }
}
