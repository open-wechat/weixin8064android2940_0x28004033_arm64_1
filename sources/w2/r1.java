package w2;

/* loaded from: classes5.dex */
public final class r1 extends q1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f388603a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(String verbatim) {
        super(null);
        kotlin.jvm.internal.o.g(verbatim, "verbatim");
        this.f388603a = verbatim;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r1) {
            return kotlin.jvm.internal.o.b(this.f388603a, ((r1) obj).f388603a);
        }
        return false;
    }

    public int hashCode() {
        return this.f388603a.hashCode();
    }

    public String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f388603a + ')';
    }
}
