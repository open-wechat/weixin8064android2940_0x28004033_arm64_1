package hz4;

import ix4.j0;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f265877d;

    public b(e eVar) {
        this.f265877d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ix4.u uVar = ((ix4.x) ((j0) this.f265877d.f265891b.f315255c.a(j0.class))).f275050f;
        if (uVar.f275045q != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - uVar.f275045q;
            if (jCurrentTimeMillis > 100) {
                uVar.f275042n.add(Long.valueOf(jCurrentTimeMillis));
            }
        }
        uVar.f275045q = 0L;
    }
}
