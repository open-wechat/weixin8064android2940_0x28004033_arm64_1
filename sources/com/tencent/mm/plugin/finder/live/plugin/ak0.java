package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ak0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f105986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mk0 f105987e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak0(m82.h hVar, Continuation continuation, mk0 mk0Var) {
        super(2, continuation);
        this.f105986d = hVar;
        this.f105987e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ak0(this.f105986d, continuation, this.f105987e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ak0 ak0Var = (ak0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ak0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f105986d).f303333b).f303331a;
        if (jVar != null) {
            tw4.u7.g(this.f105987e.f3734d.getContext(), "\u670d\u52a1\u5f02\u5e38: " + jVar.f23798f);
        }
        return oh5.f0.f319900a;
    }
}
