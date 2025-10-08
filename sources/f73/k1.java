package f73;

/* loaded from: classes14.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final l1 f226442a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f226443b;

    /* renamed from: c, reason: collision with root package name */
    public int f226444c;

    /* renamed from: d, reason: collision with root package name */
    public final String f226445d;

    public k1(l1 stage, p0 feedLife, int i16, String reason) {
        kotlin.jvm.internal.o.g(stage, "stage");
        kotlin.jvm.internal.o.g(feedLife, "feedLife");
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f226442a = stage;
        this.f226443b = feedLife;
        this.f226444c = i16;
        this.f226445d = reason;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return this.f226442a == k1Var.f226442a && kotlin.jvm.internal.o.b(this.f226443b, k1Var.f226443b) && this.f226444c == k1Var.f226444c && kotlin.jvm.internal.o.b(this.f226445d, k1Var.f226445d);
    }

    public int hashCode() {
        return (((((this.f226442a.hashCode() * 31) + this.f226443b.hashCode()) * 31) + Integer.hashCode(this.f226444c)) * 31) + this.f226445d.hashCode();
    }

    public String toString() {
        return this.f226443b.f226492b + " - stage:" + this.f226442a + " - " + this.f226444c + " - " + this.f226445d;
    }
}
