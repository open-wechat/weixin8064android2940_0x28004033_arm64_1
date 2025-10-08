package qb2;

/* loaded from: classes3.dex */
public final class c9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f334239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334240e;

    public c9(p9 p9Var, tb2.e eVar) {
        this.f334239d = p9Var;
        this.f334240e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p9 p9Var = this.f334239d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "init ".concat(p9Var.c()), null);
        p9Var.f334792g = this.f334240e;
    }
}
