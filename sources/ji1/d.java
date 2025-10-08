package ji1;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a */
    public final long f280171a;

    /* renamed from: b */
    public final de5.c f280172b;

    public d(long j16, de5.c futureTask) {
        kotlin.jvm.internal.o.g(futureTask, "futureTask");
        this.f280171a = j16;
        this.f280172b = futureTask;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f280171a == dVar.f280171a && kotlin.jvm.internal.o.b(this.f280172b, dVar.f280172b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f280171a) * 31) + this.f280172b.hashCode();
    }

    public String toString() {
        return "DelayAutoCollapseTask(taskId=" + this.f280171a + ", futureTask=" + this.f280172b + ')';
    }
}
