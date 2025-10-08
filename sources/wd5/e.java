package wd5;

import android.os.HandlerThread;
import rd5.o;

/* loaded from: classes11.dex */
public final class e extends HandlerThread {
    @Override // java.lang.Thread
    public void interrupt() {
        super.interrupt();
        o.f344522b.a(this, getName(), getId());
    }

    @Override // android.os.HandlerThread
    public boolean quit() {
        o.f344522b.a(this, getName(), getId());
        return super.quit();
    }

    @Override // android.os.HandlerThread
    public boolean quitSafely() {
        o.f344522b.a(this, getName(), getId());
        return super.quitSafely();
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        super.start();
        o.f344522b.c(this, getName(), getId());
    }
}
