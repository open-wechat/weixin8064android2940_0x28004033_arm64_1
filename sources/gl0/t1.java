package gl0;

/* loaded from: classes11.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t1 f254222d = new t1();

    public t1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        w1 w1Var = a3.f254075d;
        boolean zB = true;
        if (!w1Var.a().g() && !nl.o.a() && !nl.k.j(nl.k.L, null, 1, null) && w1Var.a().i() <= 0 && (!nl.k.j(nl.k.F, null, 1, null) || nl.k.G.k("-1") < 0)) {
            zB = kotlin.jvm.internal.o.b("0", "1");
        }
        return Boolean.valueOf(nl.k.B.i(zB ? "1" : "0"));
    }
}
