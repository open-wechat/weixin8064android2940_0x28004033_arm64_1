package wd5;

import rd5.o;

/* loaded from: classes11.dex */
public final class b extends Thread {
    @Override // java.lang.Thread
    public void interrupt() {
        super.interrupt();
        o.f344522b.a(this, getName(), getId());
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        super.start();
        o.f344522b.c(this, getName(), getId());
    }
}
