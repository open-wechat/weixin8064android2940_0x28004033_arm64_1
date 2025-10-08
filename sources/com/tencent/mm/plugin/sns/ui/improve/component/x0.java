package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f159151d;

    /* renamed from: e, reason: collision with root package name */
    public Object f159152e;

    /* renamed from: f, reason: collision with root package name */
    public int f159153f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f159154g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159155h;

    /* renamed from: i, reason: collision with root package name */
    public int f159156i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(ImproveMainUIC improveMainUIC, Continuation continuation) {
        super(continuation);
        this.f159155h = improveMainUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$handleScrollEvent$1");
        this.f159154g = obj;
        this.f159156i |= Integer.MIN_VALUE;
        SnsMethodCalculate.markStartTimeMs("access$handleScrollEvent", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        Object objN3 = this.f159155h.N3(null, null, 0, this);
        SnsMethodCalculate.markEndTimeMs("access$handleScrollEvent", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$handleScrollEvent$1");
        return objN3;
    }
}
