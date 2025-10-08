package go3;

import com.tencent.mm.plugin.scanner.ui.BaseScanUI;

/* loaded from: classes9.dex */
public final class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f254911d;

    public g2(h2 h2Var) {
        this.f254911d = h2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h2 h2Var = this.f254911d;
        boolean z16 = h2Var.f254916d;
        if (h2Var.f254916d) {
            return;
        }
        com.tencent.mm.plugin.scanner.view.s sVar = h2Var.f254918f;
        if (sVar != null) {
            ((BaseScanUI) sVar).n7(true, true, h2Var.f254917e);
        }
        f2 f2Var = h2Var.f254919g;
        if (f2Var != null) {
            f2Var.onShow();
        }
    }
}
