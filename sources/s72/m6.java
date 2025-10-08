package s72;

/* loaded from: classes3.dex */
public final class m6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x6 f353139d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h6 f353140e;

    public m6(x6 x6Var, h6 h6Var) {
        this.f353139d = x6Var;
        this.f353140e = h6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x6 x6Var = this.f353139d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "init ".concat(x6Var.c()), null);
        x6Var.f353487h = this.f353140e;
    }
}
