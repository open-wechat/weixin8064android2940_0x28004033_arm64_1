package gk;

/* loaded from: classes13.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f247832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f247833e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f247834f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f247835g;

    public x(z zVar, boolean z16, boolean z17, String str) {
        this.f247835g = zVar;
        this.f247832d = z16;
        this.f247833e = z17;
        this.f247834f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        qe0.n nVarH;
        qe0.n nVarH2;
        z zVar = this.f247835g;
        if (zVar.l() != null && ((this.f247832d || this.f247833e) && (nVarH = zVar.l().f335957i.h(this.f247834f)) != null && (nVarH2 = zVar.l().f335957i.h(nVarH.c())) != null && nVarH2.a() != null)) {
            nVarH2.a().y(false);
            ((ul.g) zVar.d()).add(nVarH2.a());
        }
        zVar.D(true);
        zVar.q();
        zVar.f247730j = null;
    }
}
