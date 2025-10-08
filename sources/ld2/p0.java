package ld2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f297758d;

    /* renamed from: e */
    public final /* synthetic */ v0 f297759e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(m82.h hVar, Continuation continuation, v0 v0Var) {
        super(2, continuation);
        this.f297758d = hVar;
        this.f297759e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f297758d, continuation, this.f297759e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p0 p0Var = (p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f297758d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.e(this.f297759e.f297817m, "doSubscribe failed, " + aVar2, null);
        return oh5.f0.f319900a;
    }
}
