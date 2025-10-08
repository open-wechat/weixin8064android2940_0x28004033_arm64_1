package d35;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f207819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.g0 f207820e;

    public b2(l2 l2Var, x25.g0 g0Var) {
        this.f207819d = l2Var;
        this.f207820e = g0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        qb3.o oVar = (qb3.o) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactMainRecycleViewUIC", "loadStateSharedFlow loadState:" + oVar.f335231a, null);
        if (oVar.f335231a == qb3.p.f335233d) {
            l2 l2Var = this.f207819d;
            l2Var.N3().k().post(new a2(this.f207820e, l2Var));
        }
        return oh5.f0.f319900a;
    }
}
