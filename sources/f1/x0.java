package f1;

/* loaded from: classes12.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3.g0 f225369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f225370e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1.y0 f225371f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(c3.g0 g0Var, c5 c5Var, g1.y0 y0Var) {
        super(1);
        this.f225369d = g0Var;
        this.f225370e = c5Var;
        this.f225371f = y0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.z it = (o2.z) obj;
        kotlin.jvm.internal.o.g(it, "it");
        c3.g0 g0Var = this.f225369d;
        c5 c5Var = this.f225370e;
        if (g0Var != null) {
            c5Var.f224978f = it;
            v1 v1VarA = c5Var.a();
            v1 v1Var = v1.Selection;
            g1.y0 y0Var = this.f225371f;
            if (v1VarA == v1Var) {
                if (c5Var.f224981i) {
                    y0Var.n();
                } else {
                    y0Var.k();
                }
                boolean zB = g1.c1.b(y0Var, true);
                ((j1.p4) c5Var.f224982j).setValue(Boolean.valueOf(zB));
                boolean zB2 = g1.c1.b(y0Var, false);
                ((j1.p4) c5Var.f224983k).setValue(Boolean.valueOf(zB2));
            } else if (c5Var.a() == v1.Cursor) {
                boolean zB3 = g1.c1.b(y0Var, true);
                ((j1.p4) c5Var.f224984l).setValue(Boolean.valueOf(zB3));
            }
        }
        d5 d5Var = c5Var.f224979g;
        if (d5Var != null) {
            d5Var.f225006b = it;
        }
        return oh5.f0.f319900a;
    }
}
