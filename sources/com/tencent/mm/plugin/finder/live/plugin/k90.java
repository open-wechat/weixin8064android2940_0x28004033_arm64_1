package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k90 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f107143d;

    /* renamed from: e */
    public final /* synthetic */ w90 f107144e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k90(w90 w90Var, Continuation continuation) {
        super(2, continuation);
        this.f107144e = w90Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k90 k90Var = new k90(this.f107144e, continuation);
        k90Var.f107143d = obj;
        return k90Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k90 k90Var = (k90) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k90Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f107143d;
        w90 w90Var = this.f107144e;
        w90Var.f108835m = kotlinx.coroutines.l.d(x0Var, null, null, new j90(w90Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
