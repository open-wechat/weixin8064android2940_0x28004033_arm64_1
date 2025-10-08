package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class yk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ll f109152d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(ll llVar, Continuation continuation) {
        super(2, continuation);
        this.f109152d = llVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yk(this.f109152d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yk ykVar = (yk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ykVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ll.s1(this.f109152d);
        return oh5.f0.f319900a;
    }
}
