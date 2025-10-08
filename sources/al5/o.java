package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o extends n {
    public o(kotlinx.coroutines.flow.j jVar, th5.l lVar, int i16, zk5.u uVar, int i17, kotlin.jvm.internal.i iVar) {
        super(jVar, (i17 & 2) != 0 ? th5.m.f364638d : lVar, (i17 & 4) != 0 ? -3 : i16, (i17 & 8) != 0 ? zk5.u.SUSPEND : uVar);
    }

    @Override // al5.g
    public g g(th5.l lVar, int i16, zk5.u uVar) {
        return new o(this.f4232g, lVar, i16, uVar);
    }

    @Override // al5.g
    public kotlinx.coroutines.flow.j h() {
        return this.f4232g;
    }

    @Override // al5.n
    public Object j(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objA = this.f4232g.a(kVar, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
