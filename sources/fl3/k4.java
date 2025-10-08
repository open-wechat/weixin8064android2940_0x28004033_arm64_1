package fl3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import wq4.c96;

/* loaded from: classes7.dex */
public final class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c96 f231407e;

    public k4(RepairerPatchDemoUI repairerPatchDemoUI, c96 c96Var) {
        this.f231406d = repairerPatchDemoUI;
        this.f231407e = c96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerPatchDemoUI repairerPatchDemoUI = this.f231406d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = repairerPatchDemoUI.i;
        if (g0Var != null) {
            kotlin.jvm.internal.o.d(g0Var);
            if (g0Var.isShowing()) {
                com.tencent.mm.sdk.platformtools.m2.j(repairerPatchDemoUI.e, "update dialog is showing.", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(repairerPatchDemoUI.e, "show update dialog", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 27L, 1L, false);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f49160k43));
        r1Var.m(R.string.k3l);
        r1Var.a(true);
        c96 c96Var = this.f231407e;
        r1Var.b(new i4(repairerPatchDemoUI, c96Var));
        r1Var.e(new j4(c96Var));
        r1Var.o();
        repairerPatchDemoUI.i = r1Var.f198589c;
        ((du.i0) ((eu.o0) bv4.n0.c(eu.o0.class))).da();
    }
}
