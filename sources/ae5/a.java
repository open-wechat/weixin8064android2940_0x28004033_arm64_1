package ae5;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes11.dex */
public class a extends e {

    /* renamed from: d, reason: collision with root package name */
    public final ReentrantLock f2754d;

    /* renamed from: e, reason: collision with root package name */
    public final Condition f2755e;

    public a(int i16, int i17) {
        super(i16, i17);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f2754d = reentrantLock;
        this.f2755e = reentrantLock.newCondition();
    }

    @Override // be5.a, be5.b
    public void a(h hVar) {
        ReentrantLock reentrantLock = this.f2754d;
        while (!b(hVar)) {
            try {
                try {
                    reentrantLock.lock();
                    this.f2755e.await();
                    reentrantLock.unlock();
                } catch (Throwable th6) {
                    reentrantLock.unlock();
                    throw th6;
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    @Override // ae5.b, be5.a, be5.b
    public void c(h hVar) {
        ReentrantLock reentrantLock = this.f2754d;
        super.c(hVar);
        try {
            reentrantLock.lock();
            this.f2755e.signal();
        } finally {
            reentrantLock.unlock();
        }
    }
}
