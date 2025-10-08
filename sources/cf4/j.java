package cf4;

import rg0.j1;
import wq4.si3;

/* loaded from: classes10.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f23439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(u uVar) {
        super(1);
        this.f23439d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ef4.c0 it = (ef4.c0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zB = it.b();
        u uVar = this.f23439d;
        if (zB) {
            it.f220909c.o();
            u.b(uVar);
        } else {
            uVar.getClass();
            af4.n nVar = new af4.n();
            nVar.f2922g = af4.m.DIRECT_CHARGE;
            ef4.c0 c0Var = uVar.f23471c;
            if (c0Var == null) {
                kotlin.jvm.internal.o.o("consumePanel");
                throw null;
            }
            ef4.d0 d0Var = c0Var.f220908b;
            si3 si3Var = d0Var.f220945c;
            nVar.f2921f = si3Var.f409887h.f397772e.f399505d;
            ge4.l lVar = uVar.f23469a;
            nVar.f2923h = lVar.f237862j - d0Var.f220944b;
            nVar.f2920e = si3Var.f409886g;
            nVar.f2917b = lVar.f237853a;
            nVar.f2925j = false;
            boolean zB2 = it.b();
            ef4.d0 d0Var2 = it.f220908b;
            nVar.f2926k = zB2 ? 0L : d0Var2.f220943a.f237862j - d0Var2.f220944b;
            nVar.f2927l = d0Var2.f220945c;
            nVar.f2919d = new f(uVar);
            ((df4.y) ((af4.i) j1.s(af4.i.class))).d(lVar.f237854b, nVar);
        }
        return oh5.f0.f319900a;
    }
}
