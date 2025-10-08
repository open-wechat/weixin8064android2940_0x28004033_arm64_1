package lt4;

import java.util.Set;
import ph5.o1;

/* loaded from: classes4.dex */
public abstract class h0 implements i {
    @Override // lt4.i
    public Set a() {
        return o1.a(this);
    }

    @Override // lt4.i
    public i b(i cond) {
        kotlin.jvm.internal.o.g(cond, "cond");
        u uVar = new u(this);
        uVar.g(cond, k.f300491e);
        return uVar;
    }

    @Override // lt4.i
    public i d(i cond) {
        kotlin.jvm.internal.o.g(cond, "cond");
        u uVar = new u(this);
        uVar.f(cond);
        return uVar;
    }
}
