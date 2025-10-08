package p31;

import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class f0 implements t0 {

    /* renamed from: a */
    public final /* synthetic */ g0 f323999a;

    public f0(g0 g0Var) {
        this.f323999a = g0Var;
    }

    @Override // p31.t0
    /* renamed from: b */
    public void a(int i16, int i17, String str, String str2) {
        g0 g0Var = this.f323999a;
        if (((MagicBrushView) g0Var.f324002e.f324047b.f323986b.get()) == null) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: stop failed: view lost", null);
            g0Var.f324001d.a(1, -2, "view lost", null);
            return;
        }
        if (i16 != 0 || i17 != 0) {
            g0Var.f324001d.a(i16, i17, str, null);
            return;
        }
        q0 q0Var = g0Var.f324002e;
        p0 p0Var = new p0(q0Var);
        p0Var.f324041a = q0Var.f324050e;
        p0Var.f324042b = q0Var.f324051f;
        q0Var.f324047b.getClass();
        q0Var.f324049d = o0.Inited;
        q0Var.f324050e = null;
        f fVar = (f) q0Var.f324047b;
        synchronized (fVar) {
            fVar.f323996d = null;
        }
        g0Var.f324001d.a(0, 0, "ok", p0Var);
    }
}
