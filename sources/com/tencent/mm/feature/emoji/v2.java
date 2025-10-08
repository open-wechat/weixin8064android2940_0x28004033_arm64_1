package com.tencent.mm.feature.emoji;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class v2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f62675d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62676e;

    /* renamed from: f, reason: collision with root package name */
    public Object f62677f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f62678g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r3 f62679h;

    /* renamed from: i, reason: collision with root package name */
    public int f62680i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(r3 r3Var, Continuation continuation) {
        super(continuation);
        this.f62679h = r3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f62678g = obj;
        this.f62680i |= Integer.MIN_VALUE;
        return this.f62679h.Ia(null, this);
    }
}
