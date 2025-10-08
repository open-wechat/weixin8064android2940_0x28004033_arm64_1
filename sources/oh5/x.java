package oh5;

/* loaded from: classes8.dex */
public final class x implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final long f319926d;

    public static String a(long j16) {
        return h0.b(j16, 10);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return kotlin.jvm.internal.o.j(this.f319926d ^ Long.MIN_VALUE, ((x) obj).f319926d ^ Long.MIN_VALUE);
    }

    public boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f319926d == ((x) obj).f319926d;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f319926d);
    }

    public String toString() {
        return a(this.f319926d);
    }
}
