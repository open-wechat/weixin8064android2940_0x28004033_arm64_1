package gl0;

/* loaded from: classes11.dex */
public final class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a3 f254234d;

    public u2(a3 a3Var) {
        this.f254234d = a3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iE = a3.f254075d.a().e();
        a3 a3Var = this.f254234d;
        boolean z16 = false;
        if (a3.a(a3Var)) {
            a3Var.q("\u51c6\u5907\u56de\u6536\u4e3b\u8fdb\u7a0b\uff08\u8017\u65f6\u5927\u7ea6 10s\uff09");
            iE = 0;
        } else if (iE <= 0 || iE > 1440) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: bg, delayMin=" + iE, null);
            return;
        } else {
            if (!j2.f254114d.a()) {
                return;
            }
            t2 t2Var = a3Var.f254080a;
            if (t2Var != null && t2Var.f254225b) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: bg, has task with higher priority", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "recycle schedule: bg, delayMin=" + iE, null);
        a3Var.d("post-2");
        q3.j(q3.f254177i, ((long) iE) * 60000, null, 2, null);
    }
}
