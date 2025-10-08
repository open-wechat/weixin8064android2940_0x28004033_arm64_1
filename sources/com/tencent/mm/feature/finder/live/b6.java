package com.tencent.mm.feature.finder.live;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f62770d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62771e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f62772f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j6 f62773g;

    /* renamed from: h, reason: collision with root package name */
    public int f62774h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(j6 j6Var, Continuation continuation) {
        super(continuation);
        this.f62773g = j6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f62772f = obj;
        this.f62774h |= Integer.MIN_VALUE;
        return this.f62773g.da(null, this);
    }
}
