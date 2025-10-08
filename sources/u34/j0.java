package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f369621d;

    public j0(t0 t0Var) {
        this.f369621d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369621d.f369669a) {
            Iterator it = this.f369621d.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).P();
            }
        }
    }
}
