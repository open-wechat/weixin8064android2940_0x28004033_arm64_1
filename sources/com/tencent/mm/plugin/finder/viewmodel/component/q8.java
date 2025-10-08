package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class q8 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f127486d;

    /* renamed from: e */
    public final /* synthetic */ b9 f127487e;

    /* renamed from: f */
    public int f127488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(b9 b9Var, Continuation continuation) {
        super(continuation);
        this.f127487e = b9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f127486d = obj;
        this.f127488f |= Integer.MIN_VALUE;
        Object objB3 = b9.B3(this.f127487e, this);
        return objB3 == uh5.a.f373049d ? objB3 : Result.m310boximpl(objB3);
    }
}
