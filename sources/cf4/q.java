package cf4;

import wq4.oi3;

/* loaded from: classes10.dex */
public final class q implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ u f23461a;

    public q(u uVar) {
        this.f23461a = uVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.d(fVar);
        boolean zG = ff4.h.g(fVar);
        u uVar = this.f23461a;
        if (zG) {
            uVar.d(new ge4.a(ge4.j.f237845d));
            return oh5.f0.f319900a;
        }
        long j16 = ((oi3) fVar.f66523d).f406582d;
        ff4.h.l(j16);
        return new bf4.g(uVar.f23469a.f237853a, 0, 0).j().s(new p(uVar, j16));
    }
}
