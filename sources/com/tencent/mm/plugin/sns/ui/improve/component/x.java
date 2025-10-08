package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f159150d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ImproveInputUIC improveInputUIC) {
        super(0);
        this.f159150d = improveInputUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$minHeight$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$minHeight$2");
        ImproveInputUIC improveInputUIC = this.f159150d;
        Integer numValueOf = Integer.valueOf((nk.h(improveInputUIC.getContext()) + is4.a.h(improveInputUIC.getContext(), R.dimen.f36438ay)) - is4.a.h(improveInputUIC.getContext(), R.dimen.aax));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$minHeight$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$minHeight$2");
        return numValueOf;
    }
}
