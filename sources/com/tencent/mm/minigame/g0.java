package com.tencent.mm.minigame;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class g0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f65023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f65024e;

    /* renamed from: f, reason: collision with root package name */
    public int f65025f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f65024e = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f65023d = obj;
        this.f65025f |= Integer.MIN_VALUE;
        return this.f65024e.a(this);
    }
}
