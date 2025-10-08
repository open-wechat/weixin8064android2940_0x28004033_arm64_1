package com.tencent.mm.minigame;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f65040d;

    /* renamed from: e, reason: collision with root package name */
    public Object f65041e;

    /* renamed from: f, reason: collision with root package name */
    public Object f65042f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f65043g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f65044h;

    /* renamed from: i, reason: collision with root package name */
    public int f65045i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, Continuation continuation) {
        super(continuation);
        this.f65044h = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f65043g = obj;
        this.f65045i |= Integer.MIN_VALUE;
        return r.D(this.f65044h, null, null, null, this);
    }
}
