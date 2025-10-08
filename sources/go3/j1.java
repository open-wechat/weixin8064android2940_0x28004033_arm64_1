package go3;

/* loaded from: classes4.dex */
public final class j1 implements yc5.a {
    @Override // yc5.a
    public void submit(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        rd5.u0 u0Var = rd5.t0.f344539d;
        String str2 = o1.f254978i;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        de5.c cVarK = t0Var.k(runnable, 0L, str2);
        m1 m1Var = o1.f254972c;
        ((rd5.t0) rd5.t0.f344539d).h(new i1(runnable, cVarK), "MicroMsg.ScanCameraThreadPoolManager");
    }
}
