package to2;

import wq4.bp2;

/* loaded from: classes2.dex */
public final class j0 {

    /* renamed from: a */
    public final bp2 f366265a;

    /* renamed from: b */
    public final g0 f366266b;

    public j0(bp2 tab, g0 cache) {
        kotlin.jvm.internal.o.g(tab, "tab");
        kotlin.jvm.internal.o.g(cache, "cache");
        this.f366265a = tab;
        this.f366266b = cache;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.o.b(this.f366265a, j0Var.f366265a) && kotlin.jvm.internal.o.b(this.f366266b, j0Var.f366266b);
    }

    public int hashCode() {
        return (this.f366265a.hashCode() * 31) + this.f366266b.hashCode();
    }

    public String toString() {
        return "SubTabInfo(tab=" + this.f366265a + ", cache=" + this.f366266b + ')';
    }
}
