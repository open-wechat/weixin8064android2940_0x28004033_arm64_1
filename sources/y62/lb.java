package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rg1;

/* loaded from: classes3.dex */
public final class lb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rg1 f431176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f431177e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(rg1 rg1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f431176d = rg1Var;
        this.f431177e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lb(this.f431176d, this.f431177e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        lb lbVar = (lb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lbVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334709u.put(new Integer(this.f431176d.getInteger(0)), this.f431177e);
        return oh5.f0.f319900a;
    }
}
