package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f159092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f159092d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$dataUIC$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$dataUIC$2");
        AppCompatActivity activity = this.f159092d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ImproveDataUIC improveDataUIC = (ImproveDataUIC) d05.z.f207384a.a(activity).a(ImproveDataUIC.class);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$dataUIC$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$dataUIC$2");
        return improveDataUIC;
    }
}
