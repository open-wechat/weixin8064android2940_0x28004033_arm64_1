package xd2;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f422651a;

    /* renamed from: b, reason: collision with root package name */
    public final int f422652b;

    public e(String path, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f422651a = path;
        this.f422652b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f422651a, eVar.f422651a) && this.f422652b == eVar.f422652b;
    }

    public int hashCode() {
        return (this.f422651a.hashCode() * 31) + Integer.hashCode(this.f422652b);
    }

    public String toString() {
        return "LocalSelectCache(path=" + this.f422651a + ", updateTime=" + this.f422652b + ')';
    }
}
