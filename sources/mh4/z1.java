package mh4;

/* loaded from: classes5.dex */
public final class z1 {

    /* renamed from: b, reason: collision with root package name */
    public static final z1 f305334b = new z1(0);

    /* renamed from: a, reason: collision with root package name */
    public final long f305335a;

    public z1(long j16) {
        this.f305335a = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z1) && this.f305335a == ((z1) obj).f305335a;
    }

    public int hashCode() {
        return Long.hashCode(this.f305335a);
    }

    public String toString() {
        return "SearchEntryStatistics(clickTeachEnterTimestamp=" + this.f305335a + ')';
    }
}
