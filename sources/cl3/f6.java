package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerXLogUI;

/* loaded from: classes.dex */
public final class f6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerXLogUI f24818d;

    public f6(RepairerXLogUI repairerXLogUI) {
        this.f24818d = repairerXLogUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerXLogUI repairerXLogUI = this.f24818d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = repairerXLogUI.e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        repairerXLogUI.e = null;
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(repairerXLogUI);
        b4Var.f198353c = "\u6e05\u7406\u65e5\u5fd7\u6587\u4ef6\u6210\u529f";
        b4Var.c();
    }
}
