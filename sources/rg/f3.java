package rg;

/* loaded from: classes5.dex */
public final class f3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f345280a;

    /* renamed from: b, reason: collision with root package name */
    public final int f345281b;

    public f3(String name, int i16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f345280a = name;
        this.f345281b = i16;
    }

    public final int a() {
        return this.f345281b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) obj;
        return kotlin.jvm.internal.o.b(this.f345280a, f3Var.f345280a) && this.f345281b == f3Var.f345281b;
    }

    public int hashCode() {
        return (this.f345280a.hashCode() * 31) + Integer.hashCode(this.f345281b);
    }

    public String toString() {
        return this.f345281b + '-' + this.f345280a;
    }
}
