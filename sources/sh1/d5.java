package sh1;

/* loaded from: classes7.dex */
public final class d5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f356201d;

    public d5(long j16) {
        this.f356201d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.aff.affroam.l1 l1VarB = com.tencent.mm.plugin.backup.roambackup.u.f87310a.b(this.f356201d);
        if (l1VarB != null) {
            l1VarB.i();
        }
        jh1.i1 i1Var = jh1.i1.f279987a;
        long j16 = this.f356201d;
        synchronized (i1Var.c()) {
            com.tencent.mm.sdk.platformtools.m2.j("TaskManager", "stop and remove auto backup task, pkgId=" + j16, null);
            jh1.j0 j0Var = (jh1.j0) i1Var.c().get(Long.valueOf(j16));
            if (j0Var == null) {
                return;
            }
            if (j0Var instanceof jh1.v0) {
                ((jh1.v0) j0Var).t();
                i1Var.f(j16);
            }
        }
    }
}
