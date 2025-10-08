package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f369638d;

    /* renamed from: e */
    public final /* synthetic */ t0 f369639e;

    public n0(t0 t0Var, int i16) {
        this.f369639e = t0Var;
        this.f369638d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369639e.f369669a) {
            Iterator it = this.f369639e.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).N4(this.f369638d);
            }
        }
    }
}
