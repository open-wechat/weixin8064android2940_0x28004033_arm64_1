package dd;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f210130d;

    public i(k kVar) {
        this.f210130d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f210130d;
        kVar.a();
        j jVar = new j(kVar);
        hg.i.f261300a = jVar;
        w7.g.f389486a = new hg.h(jVar);
    }
}
