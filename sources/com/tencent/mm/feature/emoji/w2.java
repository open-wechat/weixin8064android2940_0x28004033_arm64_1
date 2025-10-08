package com.tencent.mm.feature.emoji;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class w2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f62689d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62690e;

    /* renamed from: f, reason: collision with root package name */
    public Object f62691f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f62692g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r3 f62693h;

    /* renamed from: i, reason: collision with root package name */
    public int f62694i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(r3 r3Var, Continuation continuation) {
        super(continuation);
        this.f62693h = r3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f62692g = obj;
        this.f62694i |= Integer.MIN_VALUE;
        return this.f62693h.Ka(null, this);
    }
}
