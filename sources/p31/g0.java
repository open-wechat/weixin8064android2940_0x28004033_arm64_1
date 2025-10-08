package p31;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f324001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f324002e;

    public g0(q0 q0Var, t0 t0Var) {
        this.f324002e = q0Var;
        this.f324001d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f324002e;
        if (!q0.a(q0Var)) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: stop failed: not started", null);
            this.f324001d.a(0, 501, "not start yet!", null);
            return;
        }
        b bVar = q0Var.f324047b;
        f0 f0Var = new f0(this);
        f fVar = (f) bVar;
        kn0.b bVar2 = fVar.f323995c;
        if (bVar2 == null) {
            f0Var.a(1, -1, "no recorder", "");
            return;
        }
        ((kn0.s) bVar2).g(new e(fVar, f0Var));
        q31.f fVar2 = fVar.f323998f;
        if (fVar2 != null) {
            fVar2.e();
        }
    }
}
