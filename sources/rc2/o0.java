package rc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.dd;
import qb2.e4;
import qb2.nc;

/* loaded from: classes3.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ e1 f344266d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f344266d = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f344266d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        nc ncVar = nc.f334681a;
        e1 e1Var = this.f344266d;
        dd ddVarJ = ncVar.j(e1Var.f344178f.R0());
        if (ddVarJ == null) {
            return null;
        }
        ((e4) ddVarJ).P(System.currentTimeMillis(), new n0(e1Var));
        return oh5.f0.f319900a;
    }
}
