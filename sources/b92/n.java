package b92;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.dd;
import qb2.e4;
import qb2.nc;

/* loaded from: classes.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ka2.w f13330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ka2.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f13330d = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f13330d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        nc ncVar = nc.f334681a;
        ka2.w wVar = this.f13330d;
        dd ddVarJ = ncVar.j(wVar.R0());
        if (ddVarJ == null) {
            return null;
        }
        ((e4) ddVarJ).P(System.currentTimeMillis(), new m(wVar));
        return oh5.f0.f319900a;
    }
}
