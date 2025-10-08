package ki1;

/* loaded from: classes13.dex */
public final class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v0 f289859d;

    public t0(v0 v0Var) {
        this.f289859d = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v0 v0Var = this.f289859d;
        v0Var.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j(v0Var.f289871a, "checkIdleInner taskId: " + jCurrentTimeMillis, null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        r0 r0Var = new r0(v0Var, jCurrentTimeMillis);
        long jIntValue = ((Number) ((oh5.n) v0.f289870f).getValue()).intValue();
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        de5.c cVarZ = t0Var.z(r0Var, jIntValue, false);
        kotlin.jvm.internal.o.d(cVarZ);
        v0Var.f289872b = new n0(jCurrentTimeMillis, cVarZ);
    }
}
