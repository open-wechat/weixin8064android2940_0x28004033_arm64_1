package y4;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f429450a;

    /* renamed from: b, reason: collision with root package name */
    public final String f429451b;

    public v(String stateName, String state) {
        kotlin.jvm.internal.o.g(stateName, "stateName");
        kotlin.jvm.internal.o.g(state, "state");
        this.f429450a = stateName;
        this.f429451b = state;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(v.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type androidx.metrics.performance.StateInfo");
        v vVar = (v) obj;
        return kotlin.jvm.internal.o.b(this.f429450a, vVar.f429450a) && kotlin.jvm.internal.o.b(this.f429451b, vVar.f429451b);
    }

    public int hashCode() {
        return (this.f429450a.hashCode() * 31) + this.f429451b.hashCode();
    }

    public String toString() {
        return this.f429450a + ": " + this.f429451b;
    }
}
