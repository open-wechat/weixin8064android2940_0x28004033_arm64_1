package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldInputUIC f158984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(SnsWsFoldInputUIC snsWsFoldInputUIC) {
        super(0);
        this.f158984d = snsWsFoldInputUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$hideFooter$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$hideFooter$1");
        SnsWsFoldInputUIC snsWsFoldInputUIC = this.f158984d;
        if (SnsWsFoldInputUIC.C3(snsWsFoldInputUIC).getVisibility() == 0) {
            SnsWsFoldInputUIC.C3(snsWsFoldInputUIC).setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$hideFooter$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$hideFooter$1");
        return f0Var;
    }
}
