package com.tencent.mm.plugin.finder.feed.model;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f102421d = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q7(this.f102421d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q7 q7Var = (q7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v7 v7Var = new v7(4, -1, "");
        v7Var.setPullType(2);
        this.f102421d.onFetchDone(v7Var);
        return oh5.f0.f319900a;
    }
}
