package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes4.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsWsFoldInputUIC f159008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(SnsWsFoldInputUIC snsWsFoldInputUIC) {
        super(0);
        this.f159008d = snsWsFoldInputUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$recycleView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$recycleView$2");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) this.f159008d.findViewById(R.id.txi);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$recycleView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$recycleView$2");
        return wxRecyclerView;
    }
}
