package m23;

import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f302067a;

    /* renamed from: b, reason: collision with root package name */
    public final String f302068b;

    public b(String version, String provider) {
        o.g(version, "version");
        o.g(provider, "provider");
        this.f302067a = version;
        this.f302068b = provider;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f302067a, bVar.f302067a) && o.b(this.f302068b, bVar.f302068b);
    }

    public int hashCode() {
        return (this.f302067a.hashCode() * 31) + this.f302068b.hashCode();
    }

    public String toString() {
        return "MBBizConfigProviderInfo(version=" + this.f302067a + ", provider=" + this.f302068b + ')';
    }
}
