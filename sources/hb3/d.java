package hb3;

import ab3.j;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class d extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final c f260465b;

    /* renamed from: c, reason: collision with root package name */
    public final j f260466c;

    public d(c source, j item) {
        o.g(source, "source");
        o.g(item, "item");
        this.f260465b = source;
        this.f260466c = item;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f260465b == dVar.f260465b && o.b(this.f260466c, dVar.f260466c);
    }

    public int hashCode() {
        return (this.f260465b.hashCode() * 31) + this.f260466c.hashCode();
    }

    public String toString() {
        return "SelectAction(source=" + this.f260465b + ", item=" + this.f260466c + ')';
    }
}
