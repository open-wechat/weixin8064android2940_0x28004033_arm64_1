package s65;

/* loaded from: classes3.dex */
public final class i3 {

    /* renamed from: a, reason: collision with root package name */
    public float f352508a;

    /* renamed from: b, reason: collision with root package name */
    public float f352509b;

    /* renamed from: c, reason: collision with root package name */
    public float f352510c;

    /* renamed from: d, reason: collision with root package name */
    public float f352511d;

    public i3(float f16, float f17, float f18, float f19) {
        this.f352508a = f16;
        this.f352509b = f17;
        this.f352510c = f18;
        this.f352511d = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) obj;
        return Float.compare(this.f352508a, i3Var.f352508a) == 0 && Float.compare(this.f352509b, i3Var.f352509b) == 0 && Float.compare(this.f352510c, i3Var.f352510c) == 0 && Float.compare(this.f352511d, i3Var.f352511d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f352508a) * 31) + Float.hashCode(this.f352509b)) * 31) + Float.hashCode(this.f352510c)) * 31) + Float.hashCode(this.f352511d);
    }

    public String toString() {
        return "topLeft:" + this.f352508a + ", topRight:" + this.f352509b + ", bottomLeft:" + this.f352510c + ", bottomRight:" + this.f352511d;
    }
}
