package com.tencent.mm.plugin.finder.playlist;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class o2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f115480d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f115480d = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o2(this.f115480d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o2 o2Var = (o2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t2 t2Var = this.f115480d.f115500c;
        if (t2Var != null) {
            t2Var.d().f(false);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
