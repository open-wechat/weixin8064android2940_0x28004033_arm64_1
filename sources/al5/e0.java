package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e0 implements kotlinx.coroutines.flow.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f4192d;

    public e0(di5.q qVar) {
        this.f4192d = qVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        f0 f0Var = new f0(this.f4192d, kVar, null);
        d0 d0Var = new d0(continuation.getContext(), continuation);
        Object objB = bl5.a.b(d0Var, d0Var, f0Var);
        return objB == uh5.a.f373049d ? objB : oh5.f0.f319900a;
    }
}
