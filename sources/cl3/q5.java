package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;

/* loaded from: classes.dex */
public final class q5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f24935d;

    public q5(RepairerUploadTestUI repairerUploadTestUI) {
        this.f24935d = repairerUploadTestUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerUploadTestUI repairerUploadTestUI = this.f24935d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = repairerUploadTestUI.h;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        repairerUploadTestUI.h = null;
    }
}
