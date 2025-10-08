package d6;

import java.util.HashMap;
import t5.a0;

/* loaded from: classes11.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final y f208282d;

    /* renamed from: e */
    public final String f208283e;

    public x(y yVar, String str) {
        this.f208282d = yVar;
        this.f208283e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f208282d.f208288d) {
            if (((x) ((HashMap) this.f208282d.f208286b).remove(this.f208283e)) != null) {
                w wVar = (w) ((HashMap) this.f208282d.f208287c).remove(this.f208283e);
                if (wVar != null) {
                    a0.c().a(w5.f.f388978p, String.format("Exceeded time limits on execution for %s", this.f208283e), new Throwable[0]);
                    ((w5.f) wVar).e();
                }
            } else {
                a0.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f208283e), new Throwable[0]);
            }
        }
    }
}
