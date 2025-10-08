package com.tencent.mm.plugin.finder.live.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xa extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f110392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ab f110393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(m82.h hVar, Continuation continuation, ab abVar) {
        super(2, continuation);
        this.f110392d = hVar;
        this.f110393e = abVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xa(this.f110392d, continuation, this.f110393e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        xa xaVar = (xa) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xaVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f110392d).f303333b).f303331a;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f110393e.H, "[requestData] errCode = " + jVar.f23798f + ", errType = " + jVar.f23797e, null);
        }
        return oh5.f0.f319900a;
    }
}
