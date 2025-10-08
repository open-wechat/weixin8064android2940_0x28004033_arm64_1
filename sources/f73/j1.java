package f73;

/* loaded from: classes14.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f226438a;

    /* renamed from: b, reason: collision with root package name */
    public int f226439b;

    public j1(p0 feedLife, int i16) {
        kotlin.jvm.internal.o.g(feedLife, "feedLife");
        this.f226438a = feedLife;
        this.f226439b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return kotlin.jvm.internal.o.b(this.f226438a, j1Var.f226438a) && this.f226439b == j1Var.f226439b;
    }

    public int hashCode() {
        return (this.f226438a.hashCode() * 31) + Integer.hashCode(this.f226439b);
    }

    public String toString() {
        return this.f226438a.f226492b + " - stage:play - " + this.f226439b;
    }
}
