package q23;

/* loaded from: classes8.dex */
public final class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ di5.l f332593d;

    /* renamed from: e */
    public final /* synthetic */ b1 f332594e;

    /* renamed from: f */
    public final /* synthetic */ String f332595f;

    public g0(di5.l lVar, b1 b1Var, String str) {
        this.f332593d = lVar;
        this.f332594e = b1Var;
        this.f332595f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b43.g0 g0Var = b43.g0.f11874a;
        j23.t tVar = this.f332594e.f332565p;
        if (tVar == null) {
            kotlin.jvm.internal.o.o("pkgManagement");
            throw null;
        }
        this.f332593d.invoke(g0Var.c(tVar, this.f332595f));
    }
}
