package com.tencent.mm.minigame;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class d0 extends vh5.d {

    /* renamed from: d */
    public Object f64990d;

    /* renamed from: e */
    public Object f64991e;

    /* renamed from: f */
    public Object f64992f;

    /* renamed from: g */
    public /* synthetic */ Object f64993g;

    /* renamed from: h */
    public final /* synthetic */ f0 f64994h;

    /* renamed from: i */
    public int f64995i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, Continuation continuation) {
        super(continuation);
        this.f64994h = f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f64993g = obj;
        this.f64995i |= Integer.MIN_VALUE;
        return this.f64994h.a(null, null, null, this);
    }
}
