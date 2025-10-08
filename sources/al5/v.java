package al5;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.z0;

/* loaded from: classes12.dex */
public final class v extends g {

    /* renamed from: g, reason: collision with root package name */
    public final Iterable f4267g;

    public v(Iterable iterable, th5.l lVar, int i16, zk5.u uVar) {
        super(lVar, i16, uVar);
        this.f4267g = iterable;
    }

    @Override // al5.g
    public Object f(zk5.r0 r0Var, Continuation continuation) {
        q0 q0Var = new q0(r0Var);
        Iterator it = this.f4267g.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.l.d(r0Var, null, null, new u((kotlinx.coroutines.flow.j) it.next(), q0Var, null), 3, null);
        }
        return oh5.f0.f319900a;
    }

    @Override // al5.g
    public g g(th5.l lVar, int i16, zk5.u uVar) {
        return new v(this.f4267g, lVar, i16, uVar);
    }

    @Override // al5.g
    public zk5.t0 i(x0 x0Var) {
        di5.p fVar = new f(this, null);
        zk5.u uVar = zk5.u.SUSPEND;
        z0 z0Var = z0.DEFAULT;
        zk5.q0 q0Var = new zk5.q0(kotlinx.coroutines.l0.b(x0Var, this.f4200d), zk5.z.a(this.f4201e, uVar, null, 4, null));
        q0Var.j0(z0Var, q0Var, fVar);
        return q0Var;
    }
}
