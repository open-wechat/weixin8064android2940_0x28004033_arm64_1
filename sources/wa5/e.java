package wa5;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f390233e = new e(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f390234a;

    /* renamed from: b, reason: collision with root package name */
    public final int f390235b;

    /* renamed from: c, reason: collision with root package name */
    public final int f390236c;

    /* renamed from: d, reason: collision with root package name */
    public final int f390237d;

    public e(int i16, int i17, int i18, int i19) {
        this.f390234a = i16;
        this.f390235b = i17;
        this.f390236c = i18;
        this.f390237d = i19;
    }

    public final boolean a() {
        return this.f390234a >= this.f390236c || this.f390235b >= this.f390237d;
    }

    public final boolean b(e other) {
        kotlin.jvm.internal.o.g(other, "other");
        return this.f390236c > other.f390234a && other.f390236c > this.f390234a && this.f390237d > other.f390235b && other.f390237d > this.f390235b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f390234a == eVar.f390234a && this.f390235b == eVar.f390235b && this.f390236c == eVar.f390236c && this.f390237d == eVar.f390237d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f390234a) * 31) + Integer.hashCode(this.f390235b)) * 31) + Integer.hashCode(this.f390236c)) * 31) + Integer.hashCode(this.f390237d);
    }

    public String toString() {
        return "IntRectCompat.fromLTRB(" + this.f390234a + ", " + this.f390235b + ", " + this.f390236c + ", " + this.f390237d + ')';
    }
}
