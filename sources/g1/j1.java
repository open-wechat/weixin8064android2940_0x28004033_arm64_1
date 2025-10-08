package g1;

/* loaded from: classes12.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f234854a;

    /* renamed from: b, reason: collision with root package name */
    public final long f234855b;

    public j1(long j16, long j17, kotlin.jvm.internal.i iVar) {
        this.f234854a = j16;
        this.f234855b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return a2.y.c(this.f234854a, j1Var.f234854a) && a2.y.c(this.f234855b, j1Var.f234855b);
    }

    public int hashCode() {
        int i16 = a2.y.f778k;
        return (Long.hashCode(this.f234854a) * 31) + Long.hashCode(this.f234855b);
    }

    public String toString() {
        return "SelectionColors(selectionHandleColor=" + ((Object) a2.y.i(this.f234854a)) + ", selectionBackgroundColor=" + ((Object) a2.y.i(this.f234855b)) + ')';
    }
}
