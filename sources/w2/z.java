package w2;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final z f388620d = new z();

    public z() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s1.c0 Saver = (s1.c0) obj;
        c it = (c) obj2;
        kotlin.jvm.internal.o.g(Saver, "$this$Saver");
        kotlin.jvm.internal.o.g(it, "it");
        Object objA = it.f388472a;
        f fVar = objA instanceof p ? f.Paragraph : objA instanceof g1 ? f.Span : objA instanceof r1 ? f.VerbatimTts : f.String;
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            objA = f1.a((p) objA, f1.f388497e, Saver);
        } else if (iOrdinal == 1) {
            objA = f1.a((g1) objA, f1.f388498f, Saver);
        } else if (iOrdinal == 2) {
            objA = f1.a((r1) objA, f1.f388496d, Saver);
        } else {
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
            s1.x xVar = f1.f388493a;
        }
        return ph5.c0.d(fVar, objA, Integer.valueOf(it.f388473b), Integer.valueOf(it.f388474c), it.f388475d);
    }
}
