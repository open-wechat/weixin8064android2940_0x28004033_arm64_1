package ki1;

/* loaded from: classes13.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f289848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f289849e;

    public q0(v0 v0Var, long j16) {
        this.f289848d = v0Var;
        this.f289849e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n0 n0Var = this.f289848d.f289872b;
        boolean z16 = false;
        if (n0Var != null && n0Var.f289819a == this.f289849e) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f289848d.f289871a, "checkIdleInner task done.", null);
            this.f289848d.f289872b = null;
        }
    }
}
