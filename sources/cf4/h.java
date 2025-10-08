package cf4;

import rg0.j1;

/* loaded from: classes10.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f23429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(u uVar) {
        super(1);
        this.f23429d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16;
        ef4.c0 it = (ef4.c0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u uVar = this.f23429d;
        uVar.getClass();
        af4.n nVar = new af4.n();
        nVar.f2924i = it.f220909c;
        nVar.f2925j = false;
        ge4.l lVar = uVar.f23469a;
        nVar.f2917b = lVar.f237853a;
        if (it.b()) {
            j16 = 0;
        } else {
            j16 = r8.f220943a.f237862j - it.f220908b.f220944b;
        }
        nVar.f2926k = j16;
        nVar.f2919d = new n(uVar);
        ((df4.y) ((af4.i) j1.s(af4.i.class))).d(lVar.f237854b, nVar);
        return oh5.f0.f319900a;
    }
}
