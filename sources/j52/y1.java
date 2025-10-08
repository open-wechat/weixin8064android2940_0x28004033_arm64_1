package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.n7;
import qb2.nc;
import wq4.ew1;
import wq4.ic2;

/* loaded from: classes.dex */
public final class y1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f277307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f277308e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(com.tencent.mm.modelbase.f fVar, b2 b2Var, Continuation continuation) {
        super(2, continuation);
        this.f277307d = fVar;
        this.f277308e = b2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y1(this.f277307d, this.f277308e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y1 y1Var = (y1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("#loadDataWithCgi cgi end. errType=");
        com.tencent.mm.modelbase.f fVar = this.f277307d;
        sb6.append(fVar.f66520a);
        sb6.append(" errCode=");
        sb6.append(fVar.f66521b);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMoreOptionSettingUIC", sb6.toString(), null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            b2.f276915g = (ic2) fVar2;
            nc ncVar = nc.f334681a;
            ew1 ew1Var = (ew1) ((ic2) fVar2).getCustom(31);
            boolean z16 = false;
            if (ew1Var != null && ew1Var.getBoolean(6)) {
                z16 = true;
            }
            nc.A = z16;
            b2 b2Var = this.f277308e;
            ((wd2.p4) ((n7) ((oh5.n) b2Var.f276918f).getValue())).D3((ic2) fVar.f66523d);
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            b2Var.C3((ic2) resp);
        }
        return oh5.f0.f319900a;
    }
}
