package com.tencent.mm.plugin.finder.feed.model;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f102438d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yl3.j f102439e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102440f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(List list, yl3.j jVar, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f102438d = list;
        this.f102439e = jVar;
        this.f102440f = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r7(this.f102438d, this.f102439e, this.f102440f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r7 r7Var = (r7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v7 v7Var = new v7(0, 0, "");
        v7Var.setIncrementList(this.f102438d);
        v7Var.setHasMore(this.f102439e.f437679b);
        v7Var.setPullType(2);
        this.f102440f.onFetchDone(v7Var);
        return oh5.f0.f319900a;
    }
}
