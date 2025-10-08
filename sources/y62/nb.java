package y62;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rg1;

/* loaded from: classes3.dex */
public final class nb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f431326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f431327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ub f431328f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(List list, ub ubVar, Continuation continuation) {
        super(2, continuation);
        this.f431327e = list;
        this.f431328f = ubVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        nb nbVar = new nb(this.f431327e, this.f431328f, continuation);
        nbVar.f431326d = obj;
        return nbVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        nb nbVar = (nb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        nbVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f431326d;
        for (rg1 rg1Var : this.f431327e) {
            qb2.nc ncVar = qb2.nc.f334681a;
            String str = (String) qb2.nc.f334709u.get(new Integer(rg1Var.getInteger(0)));
            if (str == null || kotlin.jvm.internal.o.b(str, "")) {
                ((kotlinx.coroutines.b3) kotlinx.coroutines.l.b(x0Var, null, null, new mb(rg1Var, this.f431328f, null), 3, null)).c0();
            }
        }
        return oh5.f0.f319900a;
    }
}
