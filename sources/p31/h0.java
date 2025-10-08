package p31;

import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f324006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f324007e;

    public h0(q0 q0Var, t0 t0Var) {
        this.f324007e = q0Var;
        this.f324006d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f324007e;
        if (!q0.a(q0Var)) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: abort failed: not started", null);
            this.f324006d.a(2, 401, "not start yet!", null);
            return;
        }
        f fVar = (f) q0Var.f324047b;
        kn0.b bVar = fVar.f323995c;
        if (bVar != null) {
            ((kn0.s) bVar).cancel();
            ((kn0.s) fVar.f323995c).clear();
        }
        q0Var.f324047b.getClass();
        q0Var.f324049d = o0.Inited;
        q0Var.f324050e = null;
        f fVar2 = (f) q0Var.f324047b;
        synchronized (fVar2) {
            fVar2.f323996d = null;
        }
        MagicBrushView magicBrushView = (MagicBrushView) this.f324007e.f324047b.f323986b.get();
        t0 t0Var = this.f324006d;
        if (magicBrushView == null) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: abort failed: view lost", null);
            t0Var.a(0, 0, "ok", null);
        } else {
            t0Var.a(0, 0, "ok", null);
        }
        q31.f fVar3 = fVar.f323998f;
        if (fVar3 != null) {
            fVar3.e();
        }
    }
}
