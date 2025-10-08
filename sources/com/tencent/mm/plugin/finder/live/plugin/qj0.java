package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qj0 extends vh5.d {

    /* renamed from: d */
    public Object f107993d;

    /* renamed from: e */
    public /* synthetic */ Object f107994e;

    /* renamed from: f */
    public final /* synthetic */ mk0 f107995f;

    /* renamed from: g */
    public int f107996g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj0(mk0 mk0Var, Continuation continuation) {
        super(continuation);
        this.f107995f = mk0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f107994e = obj;
        this.f107996g |= Integer.MIN_VALUE;
        return mk0.s1(this.f107995f, this);
    }
}
