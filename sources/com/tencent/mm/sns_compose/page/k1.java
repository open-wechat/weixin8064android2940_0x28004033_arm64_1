package com.tencent.mm.sns_compose.page;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k1 extends vh5.d {

    /* renamed from: d */
    public long f183031d;

    /* renamed from: e */
    public /* synthetic */ Object f183032e;

    /* renamed from: f */
    public final /* synthetic */ l1 f183033f;

    /* renamed from: g */
    public int f183034g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(l1 l1Var, Continuation continuation) {
        super(continuation);
        this.f183033f = l1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f183032e = obj;
        this.f183034g |= Integer.MIN_VALUE;
        return this.f183033f.b(null, this);
    }
}
