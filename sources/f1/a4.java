package f1;

/* loaded from: classes12.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a4 f224950d = new a4();

    public a4() {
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
            numValueOf = Integer.valueOf(deleteIfSelectedOr.c(k1Var, iC));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new c3.b(0, numValueOf.intValue() - w2.m1.c(deleteIfSelectedOr.f234851f));
        }
        return null;
    }
}
