package f1;

/* loaded from: classes12.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b4 f224960d = new b4();

    public b4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g1.p0 deleteIfSelectedOr = (g1.p0) obj;
        kotlin.jvm.internal.o.g(deleteIfSelectedOr, "$this$deleteIfSelectedOr");
        Integer numB = deleteIfSelectedOr.b();
        if (numB == null) {
            return null;
        }
        return new c3.b(w2.m1.c(deleteIfSelectedOr.f234851f) - numB.intValue(), 0);
    }
}
