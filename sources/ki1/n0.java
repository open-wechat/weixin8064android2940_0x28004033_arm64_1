package ki1;

/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f289819a;

    /* renamed from: b, reason: collision with root package name */
    public final de5.c f289820b;

    public n0(long j16, de5.c futureTask) {
        kotlin.jvm.internal.o.g(futureTask, "futureTask");
        this.f289819a = j16;
        this.f289820b = futureTask;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f289819a == n0Var.f289819a && kotlin.jvm.internal.o.b(this.f289820b, n0Var.f289820b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f289819a) * 31) + this.f289820b.hashCode();
    }

    public String toString() {
        return "CheckIdleStateTask(taskId=" + this.f289819a + ", futureTask=" + this.f289820b + ')';
    }
}
