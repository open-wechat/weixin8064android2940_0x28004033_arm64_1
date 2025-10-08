package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.km2;

/* loaded from: classes2.dex */
public final class pk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f102887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(sf2.r1 r1Var, Continuation continuation) {
        super(2, continuation);
        this.f102887d = r1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pk(this.f102887d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        pk pkVar = (pk) create((km2) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pkVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("delete see later success:");
        sf2.r1 r1Var = this.f102887d;
        sb6.append(r1Var.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", sb6.toString(), null);
        ah0.v.V(new ok(r1Var));
        return oh5.f0.f319900a;
    }
}
