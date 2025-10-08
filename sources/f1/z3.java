package f1;

/* loaded from: classes12.dex */
public final class z3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final z3 f225436d = new z3();

    public z3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Integer numValueOf;
        g1.p0 deleteIfSelectedOr = (g1.p0) obj;
        kotlin.jvm.internal.o.g(deleteIfSelectedOr, "$this$deleteIfSelectedOr");
        w2.k1 k1Var = deleteIfSelectedOr.f234848c;
        if (k1Var != null) {
            int iC = w2.m1.c(deleteIfSelectedOr.f234851f);
            ((c3.t) deleteIfSelectedOr.f234849d).getClass();
            numValueOf = Integer.valueOf(deleteIfSelectedOr.d(k1Var, iC));
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        return new c3.b(w2.m1.c(deleteIfSelectedOr.f234851f) - numValueOf.intValue(), 0);
    }
}
