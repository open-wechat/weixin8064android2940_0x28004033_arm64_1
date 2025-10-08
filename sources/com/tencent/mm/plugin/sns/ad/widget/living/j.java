package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f153939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f153940f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AdLivingStreamContainer adLivingStreamContainer, int i16, int i17) {
        super(0);
        this.f153938d = adLivingStreamContainer;
        this.f153939e = i16;
        this.f153940f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onSizeChangeCallback$1$1");
        AdLivingStreamContainer adLivingStreamContainer = this.f153938d;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onSizeChangeCallback$1$1");
        try {
            AdLivingStreamContainer.d(adLivingStreamContainer, this.f153939e, this.f153940f);
            SnsMethodCalculate.markStartTimeMs("access$getOnSizeChangedFlow$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            h2 h2Var = adLivingStreamContainer.H;
            SnsMethodCalculate.markEndTimeMs("access$getOnSizeChangedFlow$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            ((p2) h2Var).e(Boolean.TRUE);
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "onSizeChangeCallback, exp is" + th6, null);
            pw3.p.c("MicroMsg.AdLivingStreamContainer.onSizeChangeCallback", th6);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onSizeChangeCallback$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onSizeChangeCallback$1$1");
        return f0Var;
    }
}
