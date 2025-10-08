package ta0;

/* loaded from: classes11.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final de5.c f362779a;

    /* renamed from: b, reason: collision with root package name */
    public final int f362780b;

    public l(de5.c task, int i16) {
        kotlin.jvm.internal.o.g(task, "task");
        this.f362779a = task;
        this.f362780b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.o.b(this.f362779a, lVar.f362779a) && this.f362780b == lVar.f362780b;
    }

    public int hashCode() {
        return (this.f362779a.hashCode() * 31) + Integer.hashCode(this.f362780b);
    }

    public String toString() {
        return super.toString() + ", priority:" + this.f362780b + ", state:" + this.f362779a.getState();
    }
}
