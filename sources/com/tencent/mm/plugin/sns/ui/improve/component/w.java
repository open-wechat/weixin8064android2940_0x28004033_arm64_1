package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f159135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ImproveInputUIC improveInputUIC) {
        super(0);
        this.f159135d = improveInputUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$hideFooter$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$hideFooter$1");
        ImproveInputUIC improveInputUIC = this.f159135d;
        if (ImproveInputUIC.B3(improveInputUIC).getVisibility() == 0) {
            ImproveInputUIC.B3(improveInputUIC).setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$hideFooter$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$hideFooter$1");
        return f0Var;
    }
}
