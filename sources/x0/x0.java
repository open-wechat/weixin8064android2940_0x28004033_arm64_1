package x0;

/* loaded from: classes12.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2.f f419016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f419017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zk5.y0 f419018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f419019g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(m2.f fVar, y1 y1Var, zk5.y0 y0Var, boolean z16) {
        super(1);
        this.f419016d = fVar;
        this.f419017e = y1Var;
        this.f419018f = y0Var;
        this.f419019g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l2.s event = (l2.s) obj;
        kotlin.jvm.internal.o.g(event, "event");
        m2.g.a(this.f419016d, event);
        long jE = l2.m.e(event, false);
        float fD = this.f419017e == y1.Vertical ? z1.e.d(jE) : z1.e.c(jE);
        event.a();
        if (this.f419019g) {
            fD *= -1;
        }
        this.f419018f.g(new t(fD, event.f295239c, null));
        return oh5.f0.f319900a;
    }
}
