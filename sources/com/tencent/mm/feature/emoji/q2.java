package com.tencent.mm.feature.emoji;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class q2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f62584d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62585e;

    /* renamed from: f, reason: collision with root package name */
    public Object f62586f;

    /* renamed from: g, reason: collision with root package name */
    public int f62587g;

    /* renamed from: h, reason: collision with root package name */
    public int f62588h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f62589i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r3 f62590m;

    /* renamed from: n, reason: collision with root package name */
    public int f62591n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(r3 r3Var, Continuation continuation) {
        super(continuation);
        this.f62590m = r3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f62589i = obj;
        this.f62591n |= Integer.MIN_VALUE;
        return this.f62590m.sa(null, null, null, null, 0, 0, this);
    }
}
