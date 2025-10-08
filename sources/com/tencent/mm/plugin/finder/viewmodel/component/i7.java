package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i7 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f126621d;

    /* renamed from: e */
    public final /* synthetic */ t7 f126622e;

    /* renamed from: f */
    public int f126623f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(t7 t7Var, Continuation continuation) {
        super(continuation);
        this.f126622e = t7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f126621d = obj;
        this.f126623f |= Integer.MIN_VALUE;
        Object objB3 = t7.B3(this.f126622e, this);
        return objB3 == uh5.a.f373049d ? objB3 : Result.m310boximpl(objB3);
    }
}
