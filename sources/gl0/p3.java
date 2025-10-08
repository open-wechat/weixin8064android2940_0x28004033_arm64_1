package gl0;

/* loaded from: classes11.dex */
public final class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f254168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f254169e;

    public p3(q3 q3Var, long j16) {
        this.f254168d = q3Var;
        this.f254169e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("TASK post run: ");
        q3 q3Var = this.f254168d;
        sb6.append(q3Var.f254187d);
        sb6.append(", delayActual=");
        sb6.append(System.currentTimeMillis() - this.f254169e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.ProcLifeTasks", sb6.toString(), null);
        q3.i(q3Var, null, 1, null);
    }
}
