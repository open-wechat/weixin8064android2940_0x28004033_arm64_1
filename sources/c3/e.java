package c3;

import java.util.List;
import w2.m1;
import w2.n1;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a */
    public e0 f19280a;

    /* renamed from: b */
    public f f19281b;

    public e() {
        w2.d dVar = w2.e.f388484a;
        int i16 = m1.f388579c;
        e0 e0Var = new e0(dVar, m1.f388578b, null, null);
        this.f19280a = e0Var;
        this.f19281b = new f(dVar, e0Var.f19283b, null);
    }

    public final e0 a(List editCommands) {
        kotlin.jvm.internal.o.g(editCommands, "editCommands");
        int size = editCommands.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((d) editCommands.get(i16)).a(this.f19281b);
        }
        w2.d dVar = new w2.d(this.f19281b.toString(), null, null, 6, null);
        f fVar = this.f19281b;
        long jA = n1.a(fVar.f19286b, fVar.f19287c);
        f fVar2 = this.f19281b;
        int i17 = fVar2.f19288d;
        e0 e0Var = new e0(dVar, jA, i17 != -1 ? new m1(n1.a(i17, fVar2.f19289e)) : null, null);
        this.f19280a = e0Var;
        return e0Var;
    }
}
