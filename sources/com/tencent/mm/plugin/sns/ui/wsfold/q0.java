package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f161560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(e1 e1Var) {
        super(0);
        this.f161560d = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$bottomLoadingView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$bottomLoadingView$2");
        ImproveLoadingMoreView improveLoadingMoreView = new ImproveLoadingMoreView(this.f161560d.getContext());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$bottomLoadingView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$bottomLoadingView$2");
        return improveLoadingMoreView;
    }
}
