package f1;

/* loaded from: classes12.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f225377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(v4 v4Var) {
        super(3);
        this.f225377d = v4Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        o2.w0 layout = (o2.w0) obj;
        o2.q0 measurable = (o2.q0) obj2;
        long j16 = ((i3.c) obj3).f266494a;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        z0.a3.d(v1.p.f377778d, Float.NaN, Float.NaN);
        long j17 = this.f225377d.f225349f;
        o2.m1 m1VarP = measurable.p(i3.c.a(j16, ji5.p.f((int) (j17 >> 32), i3.c.j(j16), i3.c.h(j16)), 0, ji5.p.f(i3.q.b(j17), i3.c.i(j16), i3.c.g(j16)), 0, 10, null));
        return o2.u0.b(layout, m1VarP.f316012d, m1VarP.f316013e, null, new w4(m1VarP), 4, null);
    }
}
