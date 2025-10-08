package com.tencent.mm.plugin.finder.assist;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f96540d;

    /* renamed from: e, reason: collision with root package name */
    public Object f96541e;

    /* renamed from: f, reason: collision with root package name */
    public Object f96542f;

    /* renamed from: g, reason: collision with root package name */
    public Object f96543g;

    /* renamed from: h, reason: collision with root package name */
    public Object f96544h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f96545i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r7 f96546m;

    /* renamed from: n, reason: collision with root package name */
    public int f96547n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(r7 r7Var, Continuation continuation) {
        super(continuation);
        this.f96546m = r7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f96545i = obj;
        this.f96547n |= Integer.MIN_VALUE;
        return this.f96546m.b(null, null, null, null, false, false, this);
    }
}
