package com.tencent.mm.plugin.sns.ui.wsfold;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f161558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f161558d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$avoidLeakUIC$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$avoidLeakUIC$2");
        AppCompatActivity activity = this.f161558d;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.sns.ui.improve.component.l lVar = (com.tencent.mm.plugin.sns.ui.improve.component.l) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.sns.ui.improve.component.l.class);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$avoidLeakUIC$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$avoidLeakUIC$2");
        return lVar;
    }
}
