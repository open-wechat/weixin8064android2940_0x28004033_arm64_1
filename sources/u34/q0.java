package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f369652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f369653e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f369654f;

    public q0(t0 t0Var, String str, String str2) {
        this.f369654f = t0Var;
        this.f369652d = str;
        this.f369653e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369654f.f369669a) {
            Iterator it = this.f369654f.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).I2(this.f369652d, this.f369653e);
            }
        }
    }
}
