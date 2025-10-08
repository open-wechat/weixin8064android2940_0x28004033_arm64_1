package fi4;

import ci4.m;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f229607a;

    /* renamed from: b, reason: collision with root package name */
    public final m f229608b;

    public g(String id6, m type) {
        o.g(id6, "id");
        o.g(type, "type");
        this.f229607a = id6;
        this.f229608b = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return o.b(this.f229607a, gVar.f229607a) && this.f229608b == gVar.f229608b;
    }

    public int hashCode() {
        return (this.f229607a.hashCode() * 31) + this.f229608b.hashCode();
    }

    public String toString() {
        return "FTSTeachRecyclerCacheItem(id=" + this.f229607a + ", type=" + this.f229608b + ')';
    }
}
