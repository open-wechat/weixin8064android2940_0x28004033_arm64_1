package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f369664d;

    public s0(t0 t0Var) {
        this.f369664d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369664d.f369669a) {
            Iterator it = this.f369664d.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).P3();
            }
        }
    }
}
