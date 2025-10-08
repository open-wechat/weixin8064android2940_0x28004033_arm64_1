package j12;

/* loaded from: classes9.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f276014d;

    /* renamed from: e */
    public final /* synthetic */ q12.b f276015e;

    /* renamed from: f */
    public final /* synthetic */ q12.j f276016f;

    public n(t tVar, q12.b bVar, q12.j jVar) {
        this.f276014d = tVar;
        this.f276015e = bVar;
        this.f276016f = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (p12.b bVar : this.f276014d.p3().f332220g) {
            ((i) bVar).c(this.f276015e, this.f276016f.name());
        }
    }
}
