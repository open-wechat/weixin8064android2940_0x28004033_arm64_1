package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import s65.a1;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153947d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AdLivingStreamContainer adLivingStreamContainer) {
        super(2);
        this.f153947d = adLivingStreamContainer;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onSizeChangeCallback$1");
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onSizeChangeCallback$1");
        a1.f(new j(this.f153947d, iIntValue, iIntValue2));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onSizeChangeCallback$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onSizeChangeCallback$1");
        return f0Var;
    }
}
