package com.tencent.mm.feature.finder.live;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class f6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f62843d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62844e;

    /* renamed from: f, reason: collision with root package name */
    public Object f62845f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f62846g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j6 f62847h;

    /* renamed from: i, reason: collision with root package name */
    public int f62848i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(j6 j6Var, Continuation continuation) {
        super(continuation);
        this.f62847h = j6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f62846g = obj;
        this.f62848i |= Integer.MIN_VALUE;
        return this.f62847h.ga(null, 0, null, 0L, this);
    }
}
