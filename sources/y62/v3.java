package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ y3 f431958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(y3 y3Var, Continuation continuation) {
        super(2, continuation);
        this.f431958d = y3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v3(this.f431958d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v3 v3Var = (v3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ac5.d dVarAa = ((ll2.i) ((ac5.n) bv4.n0.c(ac5.n.class))).aa(ac5.c.f2441d, ac5.a.f2434g);
        dVarAa.start();
        this.f431958d.f432212n = dVarAa;
        return oh5.f0.f319900a;
    }
}
