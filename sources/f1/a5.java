package f1;

/* loaded from: classes12.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f224951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(c5 c5Var) {
        super(1);
        this.f224951d = c5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c3.e0 it = (c3.e0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = it.f19282a.f388478d;
        c5 c5Var = this.f224951d;
        if (!kotlin.jvm.internal.o.b(str, c5Var.f224973a.f225143a.f388478d)) {
            ((j1.p4) c5Var.f224980h).setValue(v1.None);
        }
        c5Var.f224986n.invoke(it);
        j1.k3 k3Var = (j1.k3) c5Var.f224974b;
        j1.j1 j1Var = k3Var.f275694a;
        if (j1Var != null) {
            j1Var.l(k3Var, null);
        }
        return oh5.f0.f319900a;
    }
}
