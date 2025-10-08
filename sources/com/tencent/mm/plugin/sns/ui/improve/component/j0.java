package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(ImproveMainUIC improveMainUIC) {
        super(0);
        this.f159037d = improveMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$adapter$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$adapter$2");
        SnsMethodCalculate.markStartTimeMs("access$getDataUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        final ImproveMainUIC improveMainUIC = this.f159037d;
        ImproveDataUIC improveDataUICL3 = improveMainUIC.L3();
        SnsMethodCalculate.markEndTimeMs("access$getDataUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        MvvmList mvvmListF3 = improveDataUICL3.F3();
        SnsMethodCalculate.markStartTimeMs("access$buildItemConvertFactory", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        SnsMethodCalculate.markStartTimeMs("buildItemConvertFactory", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        c75.s sVar = new c75.s() { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                SnsMethodCalculate.markStartTimeMs("getItemConvert", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1");
                q0 q0Var = new q0(improveMainUIC, type);
                SnsMethodCalculate.markEndTimeMs("getItemConvert", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$buildItemConvertFactory$1");
                return q0Var;
            }
        };
        SnsMethodCalculate.markEndTimeMs("buildItemConvertFactory", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        SnsMethodCalculate.markEndTimeMs("access$buildItemConvertFactory", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        y1 y1Var = new y1(mvvmListF3, sVar, improveMainUIC);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$adapter$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$adapter$2");
        return y1Var;
    }
}
