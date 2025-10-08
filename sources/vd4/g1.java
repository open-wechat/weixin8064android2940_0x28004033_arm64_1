package vd4;

/* loaded from: classes12.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(p1 p1Var) {
        super(1);
        this.f381019d = p1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c0 it = (c0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (vn.v1.f384934b.f384772e == 0 || this.f381019d.f381087a) {
            p1 p1Var = this.f381019d;
            pd4.a aVar = p1Var.f381089c;
            p1.a(p1Var, it, aVar == null || ((rd4.a) aVar).f344459a);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new f1(this.f381019d));
        if (!nd4.b0.f310395l || yc4.v.aa().f269431k) {
            p1.b(this.f381019d);
        }
        return oh5.f0.f319900a;
    }
}
