package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f158967d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity appCompatActivity) {
        super(0);
        this.f158967d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC$dispatcher$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC$dispatcher$2");
        AppCompatActivity activity = this.f158967d;
        kotlin.jvm.internal.o.g(activity, "activity");
        n nVar = (n) d05.z.f207384a.a(activity).a(n.class);
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getHandlerDispatcher", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveDispatchUIC");
        yk5.d dVar = nVar.f159061f;
        SnsMethodCalculate.markEndTimeMs("getHandlerDispatcher", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveDispatchUIC");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC$dispatcher$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC$dispatcher$2");
        return dVar;
    }
}
