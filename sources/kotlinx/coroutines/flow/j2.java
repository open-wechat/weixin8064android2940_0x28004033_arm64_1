package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j2 implements m2, j, al5.h0 {

    /* renamed from: d */
    public final /* synthetic */ m2 f292948d;

    public j2(m2 m2Var, kotlinx.coroutines.q2 q2Var) {
        this.f292948d = m2Var;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        return this.f292948d.a(kVar, continuation);
    }

    @Override // al5.h0
    public j b(th5.l lVar, int i16, zk5.u uVar) {
        return ((i16 == 0 || i16 == -3) && uVar == zk5.u.SUSPEND) ? this : new al5.o(this, lVar, i16, uVar);
    }
}
