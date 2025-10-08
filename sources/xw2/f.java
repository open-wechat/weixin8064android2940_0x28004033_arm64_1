package xw2;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f427961a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f427962b;

    public f(boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? true : z17;
        this.f427961a = z16;
        this.f427962b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f427961a == fVar.f427961a && this.f427962b == fVar.f427962b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f427961a) * 31) + Boolean.hashCode(this.f427962b);
    }

    public String toString() {
        return "FinderReportRoute(isReportSessionEvent=" + this.f427961a + ", isReportPageEvent=" + this.f427962b + ')';
    }
}
