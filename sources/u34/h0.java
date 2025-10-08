package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f369616d;

    public h0(t0 t0Var) {
        this.f369616d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369616d.f369669a) {
            Iterator it = this.f369616d.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).Q1();
            }
        }
    }
}
