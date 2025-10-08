package u34;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f369648d;

    /* renamed from: e */
    public final /* synthetic */ int f369649e;

    /* renamed from: f */
    public final /* synthetic */ String f369650f;

    /* renamed from: g */
    public final /* synthetic */ t0 f369651g;

    public p0(t0 t0Var, int i16, int i17, String str) {
        this.f369651g = t0Var;
        this.f369648d = i16;
        this.f369649e = i17;
        this.f369650f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f369651g.f369669a) {
            Iterator it = this.f369651g.f369669a.iterator();
            while (it.hasNext()) {
                ((wv0.d) it.next()).K0(this.f369648d, this.f369649e, this.f369650f);
            }
        }
    }
}
