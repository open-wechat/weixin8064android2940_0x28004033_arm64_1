package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;

/* loaded from: classes.dex */
public final class k5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f24868d;

    public k5(RepairerUploadTestUI repairerUploadTestUI) {
        this.f24868d = repairerUploadTestUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerUploadTestUI repairerUploadTestUI = this.f24868d;
        repairerUploadTestUI.h = com.tencent.mm.ui.widget.dialog.r3.g(repairerUploadTestUI, "\u6b63\u5728\u5904\u7406...", true, 0, null);
    }
}
