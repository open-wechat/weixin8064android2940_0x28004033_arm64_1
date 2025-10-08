package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.model.s7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveEventUIC f159078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ImproveEventUIC improveEventUIC) {
        super(0);
        this.f159078d = improveEventUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$onMenuItemSelectedListener$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$onMenuItemSelectedListener$2");
        com.tencent.mm.plugin.sns.ui.listener.c cVar = new com.tencent.mm.plugin.sns.ui.listener.c(this.f159078d.getContext(), 0, new s7(1));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$onMenuItemSelectedListener$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$onMenuItemSelectedListener$2");
        return cVar;
    }
}
