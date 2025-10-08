package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.improve.component.x1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b extends pb3.t0 {
    public final x1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MvvmList mvvmList, c75.s itemConvertFactory, x1 onUpdateCallback) {
        super(mvvmList, itemConvertFactory, false);
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        kotlin.jvm.internal.o.g(onUpdateCallback, "onUpdateCallback");
        this.I = onUpdateCallback;
    }

    @Override // pb3.t0, pb3.m0
    public void i(pb3.o0 pendingData) {
        SnsMethodCalculate.markStartTimeMs("onUpdateAdapter", "com.tencent.mm.plugin.sns.ui.wsfold.SnsFoldAdapter");
        kotlin.jvm.internal.o.g(pendingData, "pendingData");
        x1 x1Var = this.I;
        x1Var.j2(pendingData);
        super.i(pendingData);
        x1Var.C1(pendingData);
        SnsMethodCalculate.markEndTimeMs("onUpdateAdapter", "com.tencent.mm.plugin.sns.ui.wsfold.SnsFoldAdapter");
    }
}
