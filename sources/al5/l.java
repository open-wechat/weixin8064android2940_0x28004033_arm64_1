package al5;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.z0;

/* loaded from: classes12.dex */
public final class l extends g {

    /* renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j f4221g;

    /* renamed from: h, reason: collision with root package name */
    public final int f4222h;

    public l(kotlinx.coroutines.flow.j jVar, int i16, th5.l lVar, int i17, zk5.u uVar) {
        super(lVar, i17, uVar);
        this.f4221g = jVar;
        this.f4222h = i16;
    }

    @Override // al5.g
    public String c() {
        return "concurrency=" + this.f4222h;
    }

    @Override // al5.g
    public Object f(zk5.r0 r0Var, Continuation continuation) {
        int i16 = kotlinx.coroutines.sync.p.f293316a;
        Object objA = this.f4221g.a(new k((q2) continuation.getContext().get(p2.f293217d), new kotlinx.coroutines.sync.o(this.f4222h, 0), r0Var, new q0(r0Var)), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    @Override // al5.g
    public g g(th5.l lVar, int i16, zk5.u uVar) {
        return new l(this.f4221g, this.f4222h, lVar, i16, uVar);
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
