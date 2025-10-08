package com.tencent.mm.plugin.finder.live.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class la extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f110099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ab f110100e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rc2.n2 f110101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(m82.h hVar, Continuation continuation, ab abVar, rc2.n2 n2Var) {
        super(2, continuation);
        this.f110099d = hVar;
        this.f110100e = abVar;
        this.f110101f = n2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new la(this.f110099d, continuation, this.f110100e, this.f110101f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        la laVar = (la) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        laVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ab.Q(this.f110100e, this.f110101f);
        return oh5.f0.f319900a;
    }
}
