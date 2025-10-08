package dd;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f210115d;

    /* renamed from: e */
    public final /* synthetic */ u7.a f210116e;

    /* renamed from: f */
    public final /* synthetic */ c f210117f;

    public b(c cVar, String str, u7.a aVar) {
        this.f210117f = cVar;
        this.f210115d = str;
        this.f210116e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f210117f.f210122e) {
            c cVar = this.f210117f;
            if (cVar.f210123f && !cVar.f210122e.contains(this.f210115d) && this.f210116e != null) {
                c cVar2 = this.f210117f;
                if (cVar2.f210124g != 0) {
                    int size = cVar2.f210122e.size();
                    c cVar3 = this.f210117f;
                    if (size < cVar3.f210124g) {
                        cVar3.f210122e.size();
                        String str = this.f210116e.f370405g;
                        c cVar4 = this.f210117f;
                        String str2 = cVar4.f210121d;
                        int i16 = cVar4.f210126i;
                        long j16 = this.f210116e.f370399a;
                        long j17 = this.f210116e.f370403e;
                        long j18 = this.f210116e.f370404f;
                        c.c(this.f210117f, this.f210115d, this.f210116e);
                    }
                } else {
                    double dRandom = Math.random();
                    c cVar5 = this.f210117f;
                    if (dRandom < cVar5.f210125h) {
                        cVar5.f210122e.size();
                        String str3 = this.f210116e.f370405g;
                        c cVar6 = this.f210117f;
                        String str4 = cVar6.f210121d;
                        int i17 = cVar6.f210126i;
                        long j19 = this.f210116e.f370399a;
                        long j26 = this.f210116e.f370403e;
                        long j27 = this.f210116e.f370404f;
                        c.c(this.f210117f, this.f210115d, this.f210116e);
                    }
                }
            }
        }
    }
}
