package hi2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f261786d;

    public d0(a1 a1Var) {
        this.f261786d = a1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        v1 v1Var = (v1) obj;
        boolean z16 = v1Var instanceof t1;
        a1 a1Var = this.f261786d;
        if (z16) {
            t1 t1Var = (t1) v1Var;
            if (t1Var.f261887a instanceof a) {
                ((c1) ((oh5.n) a1Var.f261763o).getValue()).f261785b.f102644a = ((a) t1Var.f261887a).f261747e;
            }
        } else if (v1Var instanceof u1) {
            u1 u1Var = (u1) v1Var;
            if (u1Var.f261891a instanceof a) {
                ((c1) ((oh5.n) a1Var.f261763o).getValue()).f261785b.f102644a = ((a) u1Var.f261891a).f261747e;
            }
        }
        return oh5.f0.f319900a;
    }
}
