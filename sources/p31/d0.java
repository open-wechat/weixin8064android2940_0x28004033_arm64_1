package p31;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f323989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f323990e;

    public d0(q0 q0Var, t0 t0Var) {
        this.f323990e = q0Var;
        this.f323989d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f323990e;
        boolean zA = q0.a(q0Var);
        t0 t0Var = this.f323989d;
        if (!zA) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: pause failed: not started", null);
            t0Var.a(2, 201, "not start yet!", null);
            return;
        }
        o0 o0Var = q0Var.f324049d;
        o0 o0Var2 = o0.Paused;
        if (o0Var == o0Var2) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: pause failed: already paused!", null);
            t0Var.a(2, 202, "already paused!", null);
            return;
        }
        q0Var.f324049d = o0Var2;
        f fVar = (f) q0Var.f324047b;
        kn0.b bVar = fVar.f323995c;
        if (bVar == null) {
            t0Var.a(0, 0, "ok", null);
            return;
        }
        ((kn0.s) bVar).pause();
        q31.f fVar2 = fVar.f323998f;
        if (fVar2 != null) {
            fVar2.c();
        }
        t0Var.a(0, 0, "ok", null);
    }
}
