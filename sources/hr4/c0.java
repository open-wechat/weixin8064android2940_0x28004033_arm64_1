package hr4;

/* loaded from: classes11.dex */
public class c0 extends f0 {

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ d0 f264581u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, b0 b0Var) {
        super(b0Var);
        this.f264581u = d0Var;
    }

    @Override // hr4.g0
    public void k() {
        o0.a(4, "MicroMsg.recovery.combination", "safePoint finish, switch to signal handler");
        d0 d0Var = this.f264581u;
        if (d0Var.f264585t == null) {
            d0Var.f264585t = d0Var.k();
        }
        o0.a(4, "MicroMsg.recovery.safePoint", "#finish");
        if (this.f264588r.get()) {
            o0.a(4, "MicroMsg.recovery.safePoint", "clear crash point");
            c();
            b();
            i(true);
        }
    }
}
