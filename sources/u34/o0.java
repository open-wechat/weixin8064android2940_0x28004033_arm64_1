package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f369640d;

    /* renamed from: e */
    public final /* synthetic */ t0 f369641e;

    public o0(t0 t0Var, String str) {
        this.f369641e = t0Var;
        this.f369640d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369641e.f369669a) {
            Iterator it = this.f369641e.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).n5(this.f369640d);
            }
        }
    }
}
