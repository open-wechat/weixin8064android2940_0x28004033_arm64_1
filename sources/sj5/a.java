package sj5;

import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final c f356862a;

    /* renamed from: b, reason: collision with root package name */
    public final g f356863b;

    static {
        c.j(i.f356886f);
    }

    public a(c packageName, g callableName) {
        o.g(packageName, "packageName");
        o.g(callableName, "callableName");
        this.f356862a = packageName;
        this.f356863b = callableName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f356862a, aVar.f356862a) && o.b(null, null) && o.b(this.f356863b, aVar.f356863b) && o.b(null, null);
    }

    public int hashCode() {
        return (((((this.f356862a.hashCode() * 31) + 0) * 31) + this.f356863b.hashCode()) * 31) + 0;
    }

    public String toString() {
        String str = i0.s(this.f356862a.b(), '.', '/', false, 4, null) + "/" + this.f356863b;
        o.f(str, "toString(...)");
        return str;
    }
}
