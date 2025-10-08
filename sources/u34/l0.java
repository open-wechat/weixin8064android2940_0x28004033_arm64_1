package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f369629d;

    /* renamed from: e */
    public final /* synthetic */ int f369630e;

    /* renamed from: f */
    public final /* synthetic */ int f369631f;

    /* renamed from: g */
    public final /* synthetic */ t0 f369632g;

    public l0(t0 t0Var, String str, int i16, int i17) {
        this.f369632g = t0Var;
        this.f369629d = str;
        this.f369630e = i16;
        this.f369631f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369632g.f369669a) {
            Iterator it = this.f369632g.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).H1(this.f369629d, this.f369630e, this.f369631f);
            }
        }
    }
}
