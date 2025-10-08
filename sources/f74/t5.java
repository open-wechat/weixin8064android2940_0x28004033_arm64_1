package f74;

import gf5.uc0;
import gf5.vc0;

/* loaded from: classes9.dex */
public final class t5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vc0 f226984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(vc0 vc0Var) {
        super(1);
        this.f226984d = vc0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        uc0 it = (uc0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        uc0 uc0Var = new uc0();
        uc0Var.parseFrom(it.getData());
        uc0Var.c(1903);
        uc0Var.f244989d = this.f226984d.f245476d;
        uc0Var.Z1.put(1, Boolean.TRUE);
        return uc0Var;
    }
}
