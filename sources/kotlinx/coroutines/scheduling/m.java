package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.b1;

/* loaded from: classes12.dex */
public final class m extends j {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f293259d;

    public m(Runnable runnable, long j16, k kVar) {
        super(j16, kVar);
        this.f293259d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f293259d.run();
        } finally {
            this.taskContext.getClass();
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Task[");
        Runnable runnable = this.f293259d;
        sb6.append(runnable.getClass().getSimpleName());
        sb6.append('@');
        sb6.append(b1.a(runnable));
        sb6.append(", ");
        sb6.append(this.submissionTime);
        sb6.append(", ");
        sb6.append(this.taskContext);
        sb6.append(']');
        return sb6.toString();
    }
}
