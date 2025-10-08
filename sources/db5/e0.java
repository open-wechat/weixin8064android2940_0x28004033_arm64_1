package db5;

/* loaded from: classes6.dex */
public final class e0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e0 f209855c;

    /* renamed from: a, reason: collision with root package name */
    public final int f209856a;

    /* renamed from: b, reason: collision with root package name */
    public final c0 f209857b;

    static {
        c0.f209850a.getClass();
        f209855c = new e0(3, b0.f209849b);
    }

    public e0(int i16, c0 decider) {
        kotlin.jvm.internal.o.g(decider, "decider");
        this.f209856a = i16;
        this.f209857b = decider;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f209856a == e0Var.f209856a && kotlin.jvm.internal.o.b(this.f209857b, e0Var.f209857b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f209856a) * 31) + this.f209857b.hashCode();
    }

    public String toString() {
        return "ReadMode(sizeType=" + this.f209856a + ", decider=" + this.f209857b + ')';
    }
}
