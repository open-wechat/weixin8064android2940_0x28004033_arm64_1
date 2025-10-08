package gp0;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f255109a;

    /* renamed from: b, reason: collision with root package name */
    public final int f255110b;

    public j(String name, int i16) {
        o.g(name, "name");
        this.f255109a = name;
        this.f255110b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return o.b(this.f255109a, jVar.f255109a) && this.f255110b == jVar.f255110b;
    }

    public int hashCode() {
        return (this.f255109a.hashCode() * 31) + Integer.hashCode(this.f255110b);
    }

    public String toString() {
        return "FilterCategoryInfo(name=" + this.f255109a + ", id=" + this.f255110b + ')';
    }
}
