package d6;

import androidx.work.impl.WorkDatabase;
import c6.g0;
import java.util.HashMap;
import t5.a0;
import t5.q0;

/* loaded from: classes11.dex */
public class n implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    public static final String f208256g = a0.e("StopWorkRunnable");

    /* renamed from: d, reason: collision with root package name */
    public final u5.w f208257d;

    /* renamed from: e, reason: collision with root package name */
    public final String f208258e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f208259f;

    public n(u5.w wVar, String str, boolean z16) {
        this.f208257d = wVar;
        this.f208258e = str;
        this.f208259f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zContainsKey;
        boolean zI;
        u5.w wVar = this.f208257d;
        WorkDatabase workDatabase = wVar.f369966c;
        u5.e eVar = wVar.f369969f;
        c6.x xVarN = workDatabase.n();
        workDatabase.c();
        try {
            String str = this.f208258e;
            synchronized (eVar.f369937q) {
                zContainsKey = ((HashMap) eVar.f369932i).containsKey(str);
            }
            if (this.f208259f) {
                zI = this.f208257d.f369969f.h(this.f208258e);
            } else {
                if (!zContainsKey) {
                    g0 g0Var = (g0) xVarN;
                    if (g0Var.f(this.f208258e) == q0.RUNNING) {
                        g0Var.p(q0.ENQUEUED, this.f208258e);
                    }
                }
                zI = this.f208257d.f369969f.i(this.f208258e);
            }
            a0.c().a(f208256g, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f208258e, Boolean.valueOf(zI)), new Throwable[0]);
            workDatabase.h();
        } finally {
            workDatabase.f();
        }
    }
}
