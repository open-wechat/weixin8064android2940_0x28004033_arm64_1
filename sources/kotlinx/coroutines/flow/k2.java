package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k2 implements e3, j, al5.h0 {

    /* renamed from: d */
    public final /* synthetic */ e3 f292951d;

    public k2(e3 e3Var, kotlinx.coroutines.q2 q2Var) {
        this.f292951d = e3Var;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        return this.f292951d.a(kVar, continuation);
    }

    @Override // al5.h0
    public j b(th5.l lVar, int i16, zk5.u uVar) {
        return ((((i16 >= 0 && i16 < 2) || i16 == -2) && uVar == zk5.u.DROP_OLDEST) || ((i16 == 0 || i16 == -3) && uVar == zk5.u.SUSPEND)) ? this : new al5.o(this, lVar, i16, uVar);
    }

    @Override // kotlinx.coroutines.flow.e3
    public Object getValue() {
        return this.f292951d.getValue();
    }
}
