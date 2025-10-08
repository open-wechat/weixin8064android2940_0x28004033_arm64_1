package wa5;

/* loaded from: classes14.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f390254e = new n(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f390255a;

    /* renamed from: b, reason: collision with root package name */
    public final float f390256b;

    /* renamed from: c, reason: collision with root package name */
    public final float f390257c;

    /* renamed from: d, reason: collision with root package name */
    public final float f390258d;

    public n(float f16, float f17, float f18, float f19) {
        this.f390255a = f16;
        this.f390256b = f17;
        this.f390257c = f18;
        this.f390258d = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(this.f390255a, nVar.f390255a) == 0 && Float.compare(this.f390256b, nVar.f390256b) == 0 && Float.compare(this.f390257c, nVar.f390257c) == 0 && Float.compare(this.f390258d, nVar.f390258d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f390255a) * 31) + Float.hashCode(this.f390256b)) * 31) + Float.hashCode(this.f390257c)) * 31) + Float.hashCode(this.f390258d);
    }

    public String toString() {
        return "RectCompat.fromLTRB(" + b.e(this.f390255a, 1) + ", " + b.e(this.f390256b, 1) + ", " + b.e(this.f390257c, 1) + ", " + b.e(this.f390258d, 1) + ')';
    }
}
