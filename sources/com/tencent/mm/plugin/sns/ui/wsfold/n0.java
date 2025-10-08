package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f161546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(e1 e1Var) {
        super(0);
        this.f161546d = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$adapter$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$adapter$2");
        SnsMethodCalculate.markStartTimeMs("access$getDataUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        final e1 e1Var = this.f161546d;
        v vVarI3 = e1Var.I3();
        SnsMethodCalculate.markEndTimeMs("access$getDataUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        MvvmList mvvmListG3 = vVarI3.G3();
        SnsMethodCalculate.markStartTimeMs("access$buildItemConvertFactory", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        SnsMethodCalculate.markStartTimeMs("buildItemConvertFactory", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        c75.s sVar = new c75.s() { // from class: com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                SnsMethodCalculate.markStartTimeMs("getItemConvert", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1");
                t0 t0Var = new t0(e1Var, type);
                SnsMethodCalculate.markEndTimeMs("getItemConvert", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1");
                return t0Var;
            }
        };
        SnsMethodCalculate.markEndTimeMs("buildItemConvertFactory", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        SnsMethodCalculate.markEndTimeMs("access$buildItemConvertFactory", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        b bVar = new b(mvvmListG3, sVar, e1Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$adapter$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$adapter$2");
        return bVar;
    }
}
