package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f159044d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f159044d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$avoidLeakUIC$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$avoidLeakUIC$2");
        AppCompatActivity activity = this.f159044d;
        kotlin.jvm.internal.o.g(activity, "activity");
        l lVar = (l) d05.z.f207384a.a(activity).a(l.class);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$avoidLeakUIC$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$avoidLeakUIC$2");
        return lVar;
    }
}
