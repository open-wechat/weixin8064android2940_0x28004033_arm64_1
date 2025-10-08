package ub1;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f371804a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f371805b;

    public a(Class clazz, di5.a aVar) {
        o.g(clazz, "clazz");
        this.f371804a = clazz;
        this.f371805b = aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f371804a, aVar.f371804a) && o.b(this.f371805b, aVar.f371805b);
    }

    public int hashCode() {
        int iHashCode = this.f371804a.hashCode() * 31;
        di5.a aVar = this.f371805b;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "WAJsApiClassDescriptor(clazz=" + this.f371804a + ", creator=" + this.f371805b + ')';
    }
}
