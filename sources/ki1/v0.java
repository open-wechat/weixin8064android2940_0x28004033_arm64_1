package ki1;

/* loaded from: classes13.dex */
public final class v0 {

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f289870f = oh5.h.a(o0.f289840d);

    /* renamed from: a, reason: collision with root package name */
    public final String f289871a;

    /* renamed from: b, reason: collision with root package name */
    public volatile n0 f289872b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f289873c;

    /* renamed from: d, reason: collision with root package name */
    public p0 f289874d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f289875e;

    public v0(String type) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f289871a = "MicroMsg.FloatBallIdleHelper-".concat(type);
    }

    public final void a() {
        n0 n0Var = this.f289872b;
        de5.c cVar = n0Var != null ? n0Var.f289820b : null;
        if (cVar == null) {
            return;
        }
        String str = this.f289871a;
        StringBuilder sb6 = new StringBuilder("cancelIdleTimer taskId: ");
        n0 n0Var2 = this.f289872b;
        sb6.append(n0Var2 != null ? Long.valueOf(n0Var2.f289819a) : null);
        sb6.append(", isDone: ");
        sb6.append(cVar.isDone());
        sb6.append(", isCancelled: ");
        sb6.append(cVar.isCancelled());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (!cVar.isDone() && !cVar.isCancelled()) {
            cVar.cancel(false);
        }
        this.f289872b = null;
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f289871a, "resetIdleState isChecking: " + this.f289875e + ", isIdle: " + this.f289873c, null);
        this.f289875e = false;
        d(false);
        if (this.f289872b != null) {
            ((rd5.t0) rd5.t0.f344539d).h(new s0(this), this.f289871a);
        }
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f289871a, "startCheckIdle isChecking: " + this.f289875e + ", isIdle: " + this.f289873c, null);
        if (this.f289875e) {
            return;
        }
        if (this.f289873c) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f289871a, "startCheckIdle is already idle, not need check", null);
            return;
        }
        this.f289875e = true;
        ((rd5.t0) rd5.t0.f344539d).h(new t0(this), this.f289871a);
    }

    public final void d(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f289871a, "updateIdleState idle: " + z16 + ", current: " + this.f289873c, null);
        if (this.f289873c != z16) {
            zs4.b.g(new u0(this, z16));
        }
    }
}
