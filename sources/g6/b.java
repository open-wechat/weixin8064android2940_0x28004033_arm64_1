package g6;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import t5.w;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ma.a f236168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f236169e;

    public b(ConstraintTrackingWorker constraintTrackingWorker, ma.a aVar) {
        this.f236169e = constraintTrackingWorker;
        this.f236168d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f236169e.f8179m) {
            if (this.f236169e.f8180n) {
                ConstraintTrackingWorker constraintTrackingWorker = this.f236169e;
                constraintTrackingWorker.f8181o.i(new w());
            } else {
                this.f236169e.f8181o.k(this.f236168d);
            }
        }
    }
}
