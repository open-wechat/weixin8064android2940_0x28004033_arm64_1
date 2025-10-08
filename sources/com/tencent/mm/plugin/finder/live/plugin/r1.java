package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f108039d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f108040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f108041f;

    /* renamed from: g, reason: collision with root package name */
    public int f108042g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(l3 l3Var, Continuation continuation) {
        super(continuation);
        this.f108041f = l3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f108040e = obj;
        this.f108042g |= Integer.MIN_VALUE;
        return l3.t1(this.f108041f, null, this);
    }
}
