package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.n7;
import qb2.nc;
import wq4.ew1;
import wq4.ic2;

/* loaded from: classes.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f277215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f277216e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(com.tencent.mm.modelbase.f fVar, s3 s3Var, Continuation continuation) {
        super(2, continuation);
        this.f277215d = fVar;
        this.f277216e = s3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f277215d, this.f277216e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s2 s2Var = (s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("#loadDataWithCgi cgi end. errType=");
        com.tencent.mm.modelbase.f fVar = this.f277215d;
        sb6.append(fVar.f66520a);
        sb6.append(" errCode=");
        sb6.append(fVar.f66521b);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", sb6.toString(), null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            ic2 ic2Var = (ic2) fVar.f66523d;
            s3.f277217p = ic2Var;
            nc ncVar = nc.f334681a;
            ew1 ew1Var = (ew1) ic2Var.getCustom(31);
            nc.A = ew1Var != null && ew1Var.getBoolean(6);
            s3 s3Var = this.f277216e;
            ((wd2.p4) ((n7) ((oh5.n) s3Var.f277220f).getValue())).D3((ic2) fVar.f66523d);
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            s3Var.G3((ic2) resp);
        }
        return oh5.f0.f319900a;
    }
}
