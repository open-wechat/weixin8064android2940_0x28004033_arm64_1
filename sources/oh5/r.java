package oh5;

/* loaded from: classes8.dex */
public final class r implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final byte f319918d;

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        return kotlin.jvm.internal.o.i(this.f319918d & 255, ((r) obj).f319918d & 255);
    }

    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f319918d == ((r) obj).f319918d;
        }
        return false;
    }

    public int hashCode() {
        return Byte.hashCode(this.f319918d);
    }

    public String toString() {
        return String.valueOf(this.f319918d & 255);
    }
}
