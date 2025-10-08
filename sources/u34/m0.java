package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f369634d;

    public m0(t0 t0Var) {
        this.f369634d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369634d.f369669a) {
            Iterator it = this.f369634d.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).j3();
            }
        }
    }
}
