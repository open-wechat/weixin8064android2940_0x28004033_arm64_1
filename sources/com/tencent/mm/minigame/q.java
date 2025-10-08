package com.tencent.mm.minigame;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class q extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f65064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f65065e;

    /* renamed from: f, reason: collision with root package name */
    public int f65066f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Continuation continuation) {
        super(continuation);
        this.f65065e = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f65064d = obj;
        this.f65066f |= Integer.MIN_VALUE;
        return this.f65065e.H(null, this);
    }
}
