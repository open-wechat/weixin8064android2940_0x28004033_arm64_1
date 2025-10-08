package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import wq4.c96;

/* loaded from: classes9.dex */
public final class h4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c96 f231379e;

    public h4(RepairerPatchDemoUI repairerPatchDemoUI, c96 c96Var) {
        this.f231378d = repairerPatchDemoUI;
        this.f231379e = c96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerPatchDemoUI repairerPatchDemoUI = this.f231378d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = repairerPatchDemoUI.i;
        if (g0Var != null) {
            kotlin.jvm.internal.o.d(g0Var);
            if (g0Var.isShowing()) {
                com.tencent.mm.sdk.platformtools.m2.j(repairerPatchDemoUI.e, "update dialog is showing.", null);
                return;
            }
        }
        c96 c96Var = this.f231379e;
        if (c96Var.f396257t == 4) {
            ((du.e0) ((eu.l0) bv4.n0.c(eu.l0.class))).getClass();
            fy2.f.k(121);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 121L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 60L, 1L, false);
        }
        repairerPatchDemoUI.i = tw4.e1.B(repairerPatchDemoUI.getContext(), c96Var.f396250m, c96Var.f396249i, c96Var.f396251n, c96Var.f396252o, false, new f4(repairerPatchDemoUI, c96Var), new g4(c96Var));
        ((du.i0) ((eu.o0) bv4.n0.c(eu.o0.class))).da();
    }
}
