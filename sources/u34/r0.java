package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f369658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f369659e;

    public r0(t0 t0Var, String str) {
        this.f369659e = t0Var;
        this.f369658d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369659e.f369669a) {
            Iterator it = this.f369659e.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).U0(this.f369658d);
            }
        }
    }
}
