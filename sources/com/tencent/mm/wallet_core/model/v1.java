package com.tencent.mm.wallet_core.model;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class v1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f200647d;

    /* renamed from: e, reason: collision with root package name */
    public Object f200648e;

    /* renamed from: f, reason: collision with root package name */
    public Object f200649f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f200650g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z1 f200651h;

    /* renamed from: i, reason: collision with root package name */
    public int f200652i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(z1 z1Var, Continuation continuation) {
        super(continuation);
        this.f200651h = z1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f200650g = obj;
        this.f200652i |= Integer.MIN_VALUE;
        return this.f200651h.c(null, null, this);
    }
}
