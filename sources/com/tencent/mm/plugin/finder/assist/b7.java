package com.tencent.mm.plugin.finder.assist;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f96548d;

    /* renamed from: e, reason: collision with root package name */
    public Object f96549e;

    /* renamed from: f, reason: collision with root package name */
    public Object f96550f;

    /* renamed from: g, reason: collision with root package name */
    public Object f96551g;

    /* renamed from: h, reason: collision with root package name */
    public Object f96552h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f96553i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f96554m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f96555n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r7 f96556o;

    /* renamed from: p, reason: collision with root package name */
    public int f96557p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(r7 r7Var, Continuation continuation) {
        super(continuation);
        this.f96556o = r7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f96555n = obj;
        this.f96557p |= Integer.MIN_VALUE;
        return this.f96556o.A(null, null, null, null, false, false, this);
    }
}
