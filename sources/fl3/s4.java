package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import wq4.c96;

/* loaded from: classes7.dex */
public final class s4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231478d;

    public s4(RepairerPatchDemoUI repairerPatchDemoUI) {
        this.f231478d = repairerPatchDemoUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((du.i0) ((eu.o0) bv4.n0.c(eu.o0.class))).getClass();
        c96 c96VarM = ly2.e.m();
        if (c96VarM == null) {
            this.f231478d.getClass();
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u66f4\u65b0\u6570\u636e\u4e3a\u7a7a\uff0cdialog = null", 1).show();
            com.tencent.mm.sdk.platformtools.m2.j(this.f231478d.e, "have tinker update dialogInfo is null.", null);
        } else {
            if (!((du.i0) ((eu.o0) bv4.n0.c(eu.o0.class))).aa()) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f231478d.e, "have tinker UpdateUtil.isNeedShowTinkerDialog() = " + ((du.i0) ((eu.o0) bv4.n0.c(eu.o0.class))).aa(), null);
                return;
            }
            RepairerPatchDemoUI repairerPatchDemoUI = this.f231478d;
            repairerPatchDemoUI.getClass();
            ((rd5.t0) rd5.t0.f344539d).g(new l4(repairerPatchDemoUI, c96VarM));
            com.tencent.mm.sdk.platformtools.m2.j(this.f231478d.e, "have tinker update.", null);
        }
    }
}
