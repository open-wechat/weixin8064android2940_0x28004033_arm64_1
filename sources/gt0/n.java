package gt0;

import a1.q0;
import j1.p4;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f255678d;

    public n(d0 d0Var) {
        this.f255678d = d0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        d0 d0Var = this.f255678d;
        a1.n nVarD = d0Var.d();
        int i16 = nVarD != null ? ((q0) nVarD).f296b : 0;
        if (i16 != d0Var.e()) {
            ((p4) d0Var.f255659b).setValue(Integer.valueOf(i16));
        }
        return oh5.f0.f319900a;
    }
}
