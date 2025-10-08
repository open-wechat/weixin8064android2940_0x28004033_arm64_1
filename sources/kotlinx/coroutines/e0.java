package kotlinx.coroutines;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f292827a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f292828b;

    public e0(Object obj, di5.l lVar) {
        this.f292827a = obj;
        this.f292828b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return kotlin.jvm.internal.o.b(this.f292827a, e0Var.f292827a) && kotlin.jvm.internal.o.b(this.f292828b, e0Var.f292828b);
    }

    public int hashCode() {
        Object obj = this.f292827a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f292828b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f292827a + ", onCancellation=" + this.f292828b + ')';
    }
}
