package xd2;

import com.tencent.mm.plugin.finder.assist.p0;
import g32.o0;
import kotlin.coroutines.Continuation;
import wq4.yl;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public abstract class h0 implements j0 {
    @Override // xd2.j0
    public Object a(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        yd2.s sVar = (yd2.s) this;
        StringBuilder sb6 = new StringBuilder("lxltest boxContext: ");
        p0 p0Var = p0.f96971a;
        yl ylVar = sVar.f434958b;
        sb6.append(p0Var.b(ylVar));
        String string = sb6.toString();
        yd2.h0 h0Var = sVar.f434960d;
        h0Var.b(string);
        tb2.e eVar = h0Var.f434906a;
        o0 o0Var = new o0(((x0) eVar.a(x0.class)).f444314n, sVar.f434957a, ylVar.f415305e, ((x0) eVar.a(x0.class)).f444313m, ((x0) eVar.a(x0.class)).f444317q.getLong(0), ((v0) eVar.a(v0.class)).f444185n, sVar.f434959c);
        o0Var.j().K(new g0(this, o0Var, nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
