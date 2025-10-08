package kj5;

/* loaded from: classes14.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final n f290768a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f290769b;

    public o(n qualifier, boolean z16) {
        kotlin.jvm.internal.o.g(qualifier, "qualifier");
        this.f290768a = qualifier;
        this.f290769b = z16;
    }

    public static o a(o oVar, n qualifier, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            qualifier = oVar.f290768a;
        }
        if ((i16 & 2) != 0) {
            z16 = oVar.f290769b;
        }
        oVar.getClass();
        kotlin.jvm.internal.o.g(qualifier, "qualifier");
        return new o(qualifier, z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f290768a == oVar.f290768a && this.f290769b == oVar.f290769b;
    }

    public int hashCode() {
        return (this.f290768a.hashCode() * 31) + Boolean.hashCode(this.f290769b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f290768a + ", isForWarningOnly=" + this.f290769b + ')';
    }
}
