package db5;

/* loaded from: classes14.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f209865a;

    /* renamed from: b, reason: collision with root package name */
    public final float f209866b;

    /* renamed from: c, reason: collision with root package name */
    public final float f209867c;

    public g0(float f16, float f17, float f18) {
        this.f209865a = f16;
        this.f209866b = f17;
        this.f209867c = f18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Float.compare(this.f209865a, g0Var.f209865a) == 0 && Float.compare(this.f209866b, g0Var.f209866b) == 0 && Float.compare(this.f209867c, g0Var.f209867c) == 0;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f209865a) * 31) + Float.hashCode(this.f209866b)) * 31) + Float.hashCode(this.f209867c);
    }

    public String toString() {
        return "Result(minScale=" + wa5.b.c(this.f209865a, 2) + ", mediumScale=" + wa5.b.c(this.f209866b, 2) + ", maxScale=" + wa5.b.c(this.f209867c, 2) + ')';
    }
}
