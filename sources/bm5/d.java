package bm5;

/* loaded from: classes14.dex */
public final class d extends Thread {
    public d() {
        super("Okio Watchdog");
        setDaemon(true);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        g gVarA;
        while (true) {
            try {
                synchronized (g.class) {
                    try {
                        gVarA = g.f17048k.a();
                        if (gVarA == g.f17047j) {
                            g.f17047j = null;
                            return;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                if (gVarA != null) {
                    gVarA.l();
                }
            } catch (InterruptedException unused) {
                continue;
            }
        }
    }
}
