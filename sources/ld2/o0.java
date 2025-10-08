package ld2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class o0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f297726d;

    /* renamed from: e, reason: collision with root package name */
    public Object f297727e;

    /* renamed from: f, reason: collision with root package name */
    public int f297728f;

    /* renamed from: g, reason: collision with root package name */
    public int f297729g;

    /* renamed from: h, reason: collision with root package name */
    public int f297730h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f297731i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ v0 f297732m;

    /* renamed from: n, reason: collision with root package name */
    public int f297733n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f297732m = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297731i = obj;
        this.f297733n |= Integer.MIN_VALUE;
        return this.f297732m.P3(null, this);
    }
}
