package com.tencent.mm.feature.finder.live;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f62809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j6 f62810e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(m82.h hVar, Continuation continuation, j6 j6Var) {
        super(2, continuation);
        this.f62809d = hVar;
        this.f62810e = j6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d6(this.f62809d, continuation, this.f62810e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d6 d6Var = (d6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f62809d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f62810e.f62933d, "getEcSource failed: " + aVar2, null);
        return oh5.f0.f319900a;
    }
}
