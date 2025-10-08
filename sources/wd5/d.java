package wd5;

import java.util.concurrent.ConcurrentLinkedQueue;
import rd5.o;

/* loaded from: classes11.dex */
public final class d extends Thread {
    @Override // java.lang.Thread
    public void interrupt() {
        super.interrupt();
        f.f391265a.remove(Long.valueOf(getId()));
        o.f344522b.a(this, getName(), getId());
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        super.start();
        ConcurrentLinkedQueue concurrentLinkedQueue = f.f391265a;
        if (!concurrentLinkedQueue.contains(Long.valueOf(getId()))) {
            concurrentLinkedQueue.add(Long.valueOf(getId()));
        }
        o.f344522b.c(this, getName(), getId());
    }
}
