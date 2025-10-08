package o01;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f315809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f315810e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(di5.q qVar, com.tencent.mm.modelbase.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f315809d = qVar;
        this.f315810e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f315809d, this.f315810e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.modelbase.f fVar = this.f315810e;
        this.f315809d.invoke(new Integer(fVar.f66520a), new Integer(fVar.f66521b), fVar.f66522c);
        return oh5.f0.f319900a;
    }
}
