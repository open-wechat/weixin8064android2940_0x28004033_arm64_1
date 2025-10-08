package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f159004d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f159005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159006f;

    /* renamed from: g, reason: collision with root package name */
    public int f159007g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(ImproveMainUIC improveMainUIC, Continuation continuation) {
        super(continuation);
        this.f159006f = improveMainUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$3");
        this.f159005e = obj;
        this.f159007g |= Integer.MIN_VALUE;
        Object objOnScrollStateChanged = this.f159006f.onScrollStateChanged(null, null, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$3");
        return objOnScrollStateChanged;
    }
}
