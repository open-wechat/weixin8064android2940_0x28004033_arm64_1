package g6;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import c6.g0;
import c6.w;
import java.util.Collections;
import t5.a0;
import t5.v;
import y5.d;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ConstraintTrackingWorker f236167d;

    public a(ConstraintTrackingWorker constraintTrackingWorker) {
        this.f236167d = constraintTrackingWorker;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConstraintTrackingWorker constraintTrackingWorker = this.f236167d;
        String strC = constraintTrackingWorker.f8141e.f8148b.c("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strC)) {
            a0.c().b(ConstraintTrackingWorker.f8177q, "No worker to delegate to.", new Throwable[0]);
            constraintTrackingWorker.f8181o.i(new v());
            return;
        }
        ListenableWorker listenableWorkerA = constraintTrackingWorker.f8141e.f8151e.a(constraintTrackingWorker.f8140d, strC, constraintTrackingWorker.f8178i);
        constraintTrackingWorker.f8182p = listenableWorkerA;
        if (listenableWorkerA == null) {
            a0.c().a(ConstraintTrackingWorker.f8177q, "No worker to delegate to.", new Throwable[0]);
            constraintTrackingWorker.f8181o.i(new v());
            return;
        }
        w wVarI = ((g0) u5.w.c(constraintTrackingWorker.f8140d).f369966c.n()).i(constraintTrackingWorker.f8141e.f8147a.toString());
        if (wVarI == null) {
            constraintTrackingWorker.f8181o.i(new v());
            return;
        }
        Context context = constraintTrackingWorker.f8140d;
        d dVar = new d(context, u5.w.c(context).f369967d, constraintTrackingWorker);
        dVar.b(Collections.singletonList(wVarI));
        if (!dVar.a(constraintTrackingWorker.f8141e.f8147a.toString())) {
            a0.c().a(ConstraintTrackingWorker.f8177q, String.format("Constraints not met for delegate %s. Requesting retry.", strC), new Throwable[0]);
            constraintTrackingWorker.f8181o.i(new t5.w());
            return;
        }
        a0.c().a(ConstraintTrackingWorker.f8177q, String.format("Constraints met for delegate %s", strC), new Throwable[0]);
        try {
            ma.a aVarE = constraintTrackingWorker.f8182p.e();
            aVarE.addListener(new b(constraintTrackingWorker, aVarE), constraintTrackingWorker.f8141e.f8149c);
        } catch (Throwable th6) {
            a0 a0VarC = a0.c();
            String str = ConstraintTrackingWorker.f8177q;
            a0VarC.a(str, String.format("Delegated worker %s threw exception in startWork.", strC), th6);
            synchronized (constraintTrackingWorker.f8179m) {
                if (constraintTrackingWorker.f8180n) {
                    a0.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                    constraintTrackingWorker.f8181o.i(new t5.w());
                } else {
                    constraintTrackingWorker.f8181o.i(new v());
                }
            }
        }
    }
}
