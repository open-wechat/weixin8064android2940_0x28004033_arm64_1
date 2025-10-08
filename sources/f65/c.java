package f65;

/* loaded from: classes8.dex */
public class c extends d {
    public c() {
        d65.b.c("Vending.NoLooperScheduler", "This is not a handler thread! %s", Thread.currentThread());
    }

    @Override // f65.d
    public void a(Runnable runnable) {
        d65.b.c("Vending.NoLooperScheduler", "This is not a handler thread!", new Object[0]);
        runnable.run();
    }

    @Override // f65.d
    public void b(Runnable runnable, long j16) {
        d65.b.c("Vending.NoLooperScheduler", "This is not a handler thread!", new Object[0]);
        runnable.run();
    }

    @Override // f65.d
    public void c() {
    }

    @Override // f65.d
    public String d() {
        return Thread.currentThread().toString();
    }
}
