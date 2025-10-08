package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveEmptyView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159097d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(ImproveMainUIC improveMainUIC) {
        super(0);
        this.f159097d = improveMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$emptyView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$emptyView$2");
        ImproveEmptyView improveEmptyView = new ImproveEmptyView(this.f159097d.getContext());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$emptyView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$emptyView$2");
        return improveEmptyView;
    }
}
