package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class r implements j {

    /* renamed from: d */
    public final /* synthetic */ zk5.t f293026d;

    public r(zk5.t tVar) {
        this.f293026d = tVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        Object objA = t.a(kVar, this.f293026d.e(), true, continuation);
        uh5.a aVar = uh5.a.f373049d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (objA != aVar) {
            objA = f0Var;
        }
        return objA == aVar ? objA : f0Var;
    }
}
