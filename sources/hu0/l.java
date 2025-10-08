package hu0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f265015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f265016e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j1 j1Var, v vVar, Continuation continuation) {
        super(2, continuation);
        this.f265015d = j1Var;
        this.f265016e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f265015d, this.f265016e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h2 h2Var;
        kotlinx.coroutines.flow.h2 h2Var2;
        b bVar;
        kotlinx.coroutines.flow.h2 h2Var3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j1 j1Var = this.f265015d;
        int iOrdinal = j1Var.f264993a.ordinal();
        v vVar = this.f265016e;
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            b bVar2 = j1Var.f264993a == i1.f264967f ? (b) vVar.N3().get(j1Var.f264994b) : (b) vVar.N3().remove(j1Var.f264994b);
            if (bVar2 != null && (h2Var = bVar2.f264861b) != null) {
                j1Var.f264996d = bVar2.f264860a;
                oh5.g gVar = v.f265106n;
                vVar.L3(h2Var, j1Var);
            }
        } else if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            b bVar3 = j1Var.f264993a == i1.f264970i ? (b) vVar.O3().get(j1Var.f264994b) : (b) vVar.O3().remove(j1Var.f264994b);
            if (bVar3 != null && (h2Var2 = bVar3.f264861b) != null) {
                j1Var.f264996d = bVar3.f264860a;
                oh5.g gVar2 = v.f265106n;
                vVar.L3(h2Var2, j1Var);
            }
        } else if (iOrdinal == 18 && (bVar = (b) vVar.O3().get(j1Var.f264994b)) != null && (h2Var3 = bVar.f264861b) != null) {
            j1Var.f264996d = bVar.f264860a;
            vVar.L3(h2Var3, j1Var);
        }
        return oh5.f0.f319900a;
    }
}
