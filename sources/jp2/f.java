package jp2;

/* loaded from: classes4.dex */
public final class f implements c {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f281712a;

    public f(di5.l showTypesFilter) {
        kotlin.jvm.internal.o.g(showTypesFilter, "showTypesFilter");
        this.f281712a = showTypesFilter;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.o.b(this.f281712a, ((f) obj).f281712a);
    }

    public int hashCode() {
        return this.f281712a.hashCode();
    }

    public String toString() {
        return "Config(showTypesFilter=" + this.f281712a + ')';
    }
}
