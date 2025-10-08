package ki1;

/* loaded from: classes13.dex */
public final class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f289852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f289853e;

    public r0(v0 v0Var, long j16) {
        this.f289852d = v0Var;
        this.f289853e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f289852d.f289871a, "checkIdleInner run taskId: " + this.f289853e, null);
        this.f289852d.d(true);
        rd5.u0 u0Var = rd5.t0.f344539d;
        v0 v0Var = this.f289852d;
        ((rd5.t0) u0Var).h(new q0(v0Var, this.f289853e), v0Var.f289871a);
    }
}
