package tl4;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f365648d;

    public g(d dVar) {
        this.f365648d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f365648d) {
            if (this.f365648d.f365597a == null) {
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            int i16 = 0;
            for (pl4.c cVar : this.f365648d.f365597a) {
                if (cVar.c() != 1) {
                    i16++;
                } else {
                    sb6.append(((pl4.i) cVar).f328407s);
                }
            }
            this.f365648d.f365601e = xl4.c.d(sb6.toString());
            this.f365648d.f365602f = i16;
        }
    }
}
