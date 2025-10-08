package al5;

import kotlin.coroutines.Continuation;
import zk5.y0;

/* loaded from: classes10.dex */
public final class q0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final y0 f4246d;

    public q0(y0 y0Var) {
        this.f4246d = y0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objP = this.f4246d.p(obj, continuation);
        return objP == uh5.a.f373049d ? objP : oh5.f0.f319900a;
    }
}
