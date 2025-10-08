package oh5;

/* loaded from: classes8.dex */
public final class b0 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final short f319890d;

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        return kotlin.jvm.internal.o.i(this.f319890d & 65535, ((b0) obj).f319890d & 65535);
    }

    public boolean equals(Object obj) {
        if (obj instanceof b0) {
            return this.f319890d == ((b0) obj).f319890d;
        }
        return false;
    }

    public int hashCode() {
        return Short.hashCode(this.f319890d);
    }

    public String toString() {
        return String.valueOf(65535 & this.f319890d);
    }
}
