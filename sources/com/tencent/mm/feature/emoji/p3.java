package com.tencent.mm.feature.emoji;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class p3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f62571d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62572e;

    /* renamed from: f, reason: collision with root package name */
    public long f62573f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f62574g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r3 f62575h;

    /* renamed from: i, reason: collision with root package name */
    public int f62576i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(r3 r3Var, Continuation continuation) {
        super(continuation);
        this.f62575h = r3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f62574g = obj;
        this.f62576i |= Integer.MIN_VALUE;
        return this.f62575h.Ta(null, 0L, null, this);
    }
}
