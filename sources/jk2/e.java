package jk2;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f280549a;

    /* renamed from: b, reason: collision with root package name */
    public final int f280550b;

    /* renamed from: c, reason: collision with root package name */
    public final int f280551c;

    public e(String key, int i16, int i17) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f280549a = key;
        this.f280550b = i16;
        this.f280551c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f280549a, eVar.f280549a) && this.f280550b == eVar.f280550b && this.f280551c == eVar.f280551c;
    }

    public int hashCode() {
        return (((this.f280549a.hashCode() * 31) + Integer.hashCode(this.f280550b)) * 31) + Integer.hashCode(this.f280551c);
    }

    public String toString() {
        return "{" + this.f280549a + '[' + this.f280550b + ':' + this.f280551c + "]}";
    }
}
