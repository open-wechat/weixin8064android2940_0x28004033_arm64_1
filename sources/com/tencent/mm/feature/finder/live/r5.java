package com.tencent.mm.feature.finder.live;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class r5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f63025d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f63026e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z5 f63027f;

    /* renamed from: g, reason: collision with root package name */
    public int f63028g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(z5 z5Var, Continuation continuation) {
        super(continuation);
        this.f63027f = z5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f63026e = obj;
        this.f63028g |= Integer.MIN_VALUE;
        return this.f63027f.ya(null, 0, this);
    }
}
