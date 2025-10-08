package cj5;

/* loaded from: classes5.dex */
public final class i0 {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f24299d = new i0(w0.f24371g, null, null, 6, null);

    /* renamed from: a, reason: collision with root package name */
    public final w0 f24300a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.f f24301b;

    /* renamed from: c, reason: collision with root package name */
    public final w0 f24302c;

    public i0(w0 reportLevelBefore, oh5.f fVar, w0 reportLevelAfter) {
        kotlin.jvm.internal.o.g(reportLevelBefore, "reportLevelBefore");
        kotlin.jvm.internal.o.g(reportLevelAfter, "reportLevelAfter");
        this.f24300a = reportLevelBefore;
        this.f24301b = fVar;
        this.f24302c = reportLevelAfter;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f24300a == i0Var.f24300a && kotlin.jvm.internal.o.b(this.f24301b, i0Var.f24301b) && this.f24302c == i0Var.f24302c;
    }

    public int hashCode() {
        int iHashCode = this.f24300a.hashCode() * 31;
        oh5.f fVar = this.f24301b;
        return ((iHashCode + (fVar == null ? 0 : fVar.f319899g)) * 31) + this.f24302c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f24300a + ", sinceVersion=" + this.f24301b + ", reportLevelAfter=" + this.f24302c + ')';
    }

    public i0(w0 w0Var, oh5.f fVar, w0 w0Var2, int i16, kotlin.jvm.internal.i iVar) {
        this(w0Var, (i16 & 2) != 0 ? new oh5.f(1, 0, 0) : fVar, (i16 & 4) != 0 ? w0Var : w0Var2);
    }
}
