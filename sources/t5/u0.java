package t5;

import androidx.work.Worker;

/* loaded from: classes11.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Worker f361526d;

    public u0(Worker worker) {
        this.f361526d = worker;
    }

    @Override // java.lang.Runnable
    public void run() {
        Worker worker = this.f361526d;
        try {
            worker.f8146i.i(worker.h());
        } catch (Throwable th6) {
            worker.f8146i.j(th6);
        }
    }
}
