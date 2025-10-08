package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ic0 extends vh5.d {

    /* renamed from: d */
    public Object f106990d;

    /* renamed from: e */
    public Object f106991e;

    /* renamed from: f */
    public /* synthetic */ Object f106992f;

    /* renamed from: g */
    public final /* synthetic */ uc0 f106993g;

    /* renamed from: h */
    public int f106994h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic0(uc0 uc0Var, Continuation continuation) {
        super(continuation);
        this.f106993g = uc0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f106992f = obj;
        this.f106994h |= Integer.MIN_VALUE;
        return uc0.t1(this.f106993g, this);
    }
}
