package com.tencent.mm.feature.emoji;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class u2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f62654d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62655e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f62656f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f62657g;

    /* renamed from: h, reason: collision with root package name */
    public int f62658h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(r3 r3Var, Continuation continuation) {
        super(continuation);
        this.f62657g = r3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f62656f = obj;
        this.f62658h |= Integer.MIN_VALUE;
        return this.f62657g.Ba(null, null, this);
    }
}
