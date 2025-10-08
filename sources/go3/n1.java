package go3;

/* loaded from: classes4.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final de5.c f254955a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f254956b;

    public n1(de5.c task, Runnable runnable) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(runnable, "runnable");
        this.f254955a = task;
        this.f254956b = runnable;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return kotlin.jvm.internal.o.b(this.f254955a, n1Var.f254955a) && kotlin.jvm.internal.o.b(this.f254956b, n1Var.f254956b);
    }

    public int hashCode() {
        return (this.f254955a.hashCode() * 31) + this.f254956b.hashCode();
    }

    public String toString() {
        return "ScanCameraFutureTask(task=" + this.f254955a + ", runnable=" + this.f254956b + ')';
    }
}
