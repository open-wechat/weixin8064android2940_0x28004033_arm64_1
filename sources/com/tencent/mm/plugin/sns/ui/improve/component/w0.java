package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f159136d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f159137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159138f;

    /* renamed from: g, reason: collision with root package name */
    public int f159139g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(ImproveMainUIC improveMainUIC, Continuation continuation) {
        super(continuation);
        this.f159138f = improveMainUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$handleLoadMore$1");
        this.f159137e = obj;
        this.f159139g |= Integer.MIN_VALUE;
        Object objD3 = ImproveMainUIC.D3(this.f159138f, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$handleLoadMore$1");
        return objD3;
    }
}
