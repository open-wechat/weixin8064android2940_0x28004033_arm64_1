package hu0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f265042d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f265043e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(v vVar, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f265042d = vVar;
        this.f265043e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f265042d, this.f265043e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p pVar = (p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.g gVar = v.f265106n;
        v vVar = this.f265042d;
        kotlinx.coroutines.q2 q2VarB = vVar.P3().b(kotlinx.coroutines.z0.LAZY, this.f265043e);
        vVar.M3().add(q2VarB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSC", "add job:" + q2VarB.hashCode() + " and wait init, currentSize:" + vVar.M3().size(), null);
        return oh5.f0.f319900a;
    }
}
