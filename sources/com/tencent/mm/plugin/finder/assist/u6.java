package com.tencent.mm.plugin.finder.assist;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f97102d;

    /* renamed from: e, reason: collision with root package name */
    public Object f97103e;

    /* renamed from: f, reason: collision with root package name */
    public Object f97104f;

    /* renamed from: g, reason: collision with root package name */
    public Object f97105g;

    /* renamed from: h, reason: collision with root package name */
    public Object f97106h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f97107i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r7 f97108m;

    /* renamed from: n, reason: collision with root package name */
    public int f97109n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(r7 r7Var, Continuation continuation) {
        super(continuation);
        this.f97108m = r7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f97107i = obj;
        this.f97109n |= Integer.MIN_VALUE;
        return this.f97108m.x(null, null, this);
    }
}
