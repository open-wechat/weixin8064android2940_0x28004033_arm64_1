package re3;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public long f344631a;

    /* renamed from: b, reason: collision with root package name */
    public int f344632b;

    /* renamed from: c, reason: collision with root package name */
    public final String f344633c;

    public b(long j16, int i16, String name) {
        o.g(name, "name");
        this.f344631a = j16;
        this.f344632b = i16;
        this.f344633c = name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f344631a == bVar.f344631a && this.f344632b == bVar.f344632b && o.b(this.f344633c, bVar.f344633c);
    }

    public int hashCode() {
        return (((Long.hashCode(this.f344631a) * 31) + Integer.hashCode(this.f344632b)) * 31) + this.f344633c.hashCode();
    }

    public String toString() {
        return "{name=" + this.f344633c + " threadTime=" + this.f344631a + " count=" + this.f344632b + '}';
    }
}
