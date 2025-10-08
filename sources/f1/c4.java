package f1;

/* loaded from: classes12.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c4 f224972d = new c4();

    public c4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g1.p0 deleteIfSelectedOr = (g1.p0) obj;
        kotlin.jvm.internal.o.g(deleteIfSelectedOr, "$this$deleteIfSelectedOr");
        Integer numA = deleteIfSelectedOr.a();
        if (numA != null) {
            return new c3.b(0, numA.intValue() - w2.m1.c(deleteIfSelectedOr.f234851f));
        }
        return null;
    }
}
