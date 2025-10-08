package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;

/* loaded from: classes.dex */
public final class y5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f25020d;

    public y5(RepairerUploadTestUI repairerUploadTestUI) {
        this.f25020d = repairerUploadTestUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerUploadTestUI repairerUploadTestUI = this.f25020d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = repairerUploadTestUI.h;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        repairerUploadTestUI.h = null;
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(repairerUploadTestUI);
        b4Var.f198353c = "\u53d1\u9001\u6210\u529f";
        b4Var.c();
    }
}
