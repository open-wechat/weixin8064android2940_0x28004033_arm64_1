package al5;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class t extends n {

    /* renamed from: h */
    public final di5.q f4257h;

    public t(di5.q qVar, kotlinx.coroutines.flow.j jVar, th5.l lVar, int i16, zk5.u uVar) {
        super(jVar, lVar, i16, uVar);
        this.f4257h = qVar;
    }

    @Override // al5.g
    public g g(th5.l lVar, int i16, zk5.u uVar) {
        return new t(this.f4257h, this.f4232g, lVar, i16, uVar);
    }

    @Override // al5.n
    public Object j(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objF = y0.f(new s(this, kVar, null), continuation);
        return objF == uh5.a.f373049d ? objF : oh5.f0.f319900a;
    }
}
