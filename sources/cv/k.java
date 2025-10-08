package cv;

import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f206248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f206249e;

    public k(long j16, q qVar) {
        this.f206248d = j16;
        this.f206249e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizCppToNativeManagerImpl", "Timeout release ProcLife taskId=" + this.f206248d, null);
        q qVar = this.f206249e;
        long j16 = this.f206248d;
        f2 f2Var = (f2) ((LinkedHashMap) qVar.f206305b).get(Long.valueOf(j16));
        if (f2Var != null) {
            f2Var.f206216b = false;
            qVar.f206305b.remove(Long.valueOf(j16));
            nl.d0 d0Var = nl.d0.f312535a;
            synchronized (d0Var.a()) {
                d0Var.a().remove(f2Var);
            }
        }
    }
}
