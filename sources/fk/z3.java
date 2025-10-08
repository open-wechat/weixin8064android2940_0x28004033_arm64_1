package fk;

/* loaded from: classes8.dex */
public class z3 extends u3 {

    /* renamed from: p, reason: collision with root package name */
    public static final ThreadLocal f230190p = new ThreadLocal();

    /* renamed from: o, reason: collision with root package name */
    public final a4 f230191o;

    public z3(a4 a4Var, boolean z16) {
        super("MicroMsg.WASMCompatibleV8JSRuntimeLooper", z16);
        this.f230191o = a4Var;
    }

    @Override // fk.u3
    public void o() {
        super.o();
        a4 a4Var = this.f230191o;
        if (a4Var != null) {
            ((s3) a4Var).f230109a.A.getV8().pumpMessageLoopDirect();
            n(new z3$$a());
        }
    }
}
