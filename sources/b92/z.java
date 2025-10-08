package b92;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class z implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f13392d;

    public z(k0 k0Var) {
        this.f13392d = k0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        a aVar = this.f13392d.f13309n;
        c1 c1Var = aVar instanceof c1 ? (c1) aVar : null;
        if (c1Var != null) {
            c1Var.h();
        }
        return oh5.f0.f319900a;
    }
}
