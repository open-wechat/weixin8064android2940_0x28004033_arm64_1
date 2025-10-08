package ap;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f8351a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8352b;

    /* renamed from: c, reason: collision with root package name */
    public String f8353c;

    public e(long j16, int i16) {
        this.f8351a = j16;
        this.f8352b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f8351a == eVar.f8351a && this.f8352b == eVar.f8352b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f8351a) * 31) + Integer.hashCode(this.f8352b);
    }

    public String toString() {
        return "LocalFinderObjectExtWithScene(objectId=" + this.f8351a + ", commentScene=" + this.f8352b + ')';
    }
}
