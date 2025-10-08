package com.tencent.mm.plugin.finder.feed.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAccountManagent f104244d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderAccountManagent finderAccountManagent, Continuation continuation) {
        super(2, continuation);
        this.f104244d = finderAccountManagent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f104244d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = FinderAccountManagent.f103333h;
        this.f104244d.M6(true);
        return oh5.f0.f319900a;
    }
}
