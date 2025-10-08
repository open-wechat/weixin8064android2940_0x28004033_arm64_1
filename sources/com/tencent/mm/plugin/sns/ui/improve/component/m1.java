package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f159052d;

    /* renamed from: e, reason: collision with root package name */
    public Object f159053e;

    /* renamed from: f, reason: collision with root package name */
    public Object f159054f;

    /* renamed from: g, reason: collision with root package name */
    public int f159055g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f159056h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n1 f159057i;

    /* renamed from: m, reason: collision with root package name */
    public int f159058m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, Continuation continuation) {
        super(continuation);
        this.f159057i = n1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC$onScrollStateChanged$1");
        this.f159056h = obj;
        this.f159058m |= Integer.MIN_VALUE;
        Object objOnScrollStateChanged = this.f159057i.onScrollStateChanged(null, null, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC$onScrollStateChanged$1");
        return objOnScrollStateChanged;
    }
}
