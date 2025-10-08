package sf2;

/* loaded from: classes2.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    public final yc2.d0 f355440a;

    /* renamed from: b, reason: collision with root package name */
    public final String f355441b;

    public k2(yc2.d0 liveFeed, String str) {
        kotlin.jvm.internal.o.g(liveFeed, "liveFeed");
        this.f355440a = liveFeed;
        this.f355441b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) obj;
        return kotlin.jvm.internal.o.b(this.f355440a, k2Var.f355440a) && kotlin.jvm.internal.o.b(this.f355441b, k2Var.f355441b);
    }

    public int hashCode() {
        int iHashCode = this.f355440a.hashCode() * 31;
        String str = this.f355441b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ResumeReportInfo(liveFeed=" + this.f355440a + ", sessionBuffer=" + this.f355441b + ')';
    }
}
