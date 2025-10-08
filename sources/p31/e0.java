package p31;

import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f323993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f323994e;

    public e0(q0 q0Var, t0 t0Var) {
        this.f323994e = q0Var;
        this.f323993d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f323994e;
        boolean zA = q0.a(q0Var);
        t0 t0Var = this.f323993d;
        if (!zA) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: resume failed: not started", null);
            t0Var.a(2, 301, "not start yet!", null);
            return;
        }
        o0 o0Var = q0Var.f324049d;
        o0 o0Var2 = o0.Running;
        if (o0Var == o0Var2) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: resume failed: already running!", null);
            t0Var.a(2, 302, "already running!", null);
            return;
        }
        q0Var.f324049d = o0Var2;
        f fVar = (f) q0Var.f324047b;
        if (fVar.f323995c == null) {
            t0Var.a(0, 0, "ok", null);
            return;
        }
        MagicBrushView magicBrushView = (MagicBrushView) fVar.f323986b.get();
        if (magicBrushView == null) {
            t0Var.a(0, 0, "ok", null);
            return;
        }
        m31.u uVar = (m31.u) magicBrushView.getF30090e();
        if (uVar == null) {
            t0Var.a(0, 0, "ok", null);
            return;
        }
        if (!uVar.isAvailable()) {
            t0Var.a(0, 0, "ok", null);
        }
        ((kn0.s) fVar.f323995c).l(0, uVar.getSurfaceWidth(), uVar.getSurfaceHeight());
        t0Var.a(0, 0, "ok", null);
        q31.f fVar2 = fVar.f323998f;
        if (fVar2 != null) {
            fVar2.d();
        }
    }
}
