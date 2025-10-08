package s65;

/* loaded from: classes3.dex */
public final class j3 {

    /* renamed from: a, reason: collision with root package name */
    public float f352519a;

    /* renamed from: b, reason: collision with root package name */
    public float f352520b;

    /* renamed from: c, reason: collision with root package name */
    public float f352521c;

    /* renamed from: d, reason: collision with root package name */
    public float f352522d;

    public j3(float f16, float f17, float f18, float f19) {
        this.f352519a = f16;
        this.f352520b = f17;
        this.f352521c = f18;
        this.f352522d = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        return Float.compare(this.f352519a, j3Var.f352519a) == 0 && Float.compare(this.f352520b, j3Var.f352520b) == 0 && Float.compare(this.f352521c, j3Var.f352521c) == 0 && Float.compare(this.f352522d, j3Var.f352522d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f352519a) * 31) + Float.hashCode(this.f352520b)) * 31) + Float.hashCode(this.f352521c)) * 31) + Float.hashCode(this.f352522d);
    }

    public String toString() {
        return "topLeft:" + this.f352519a + ", topRight:" + this.f352520b + ", bottomLeft:" + this.f352521c + ", bottomRight:" + this.f352522d;
    }
}
