package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class r0 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24937a;

    public r0(RepairerFileListUI repairerFileListUI) {
        this.f24937a = repairerFileListUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            RepairerFileListUI repairerFileListUI = this.f24937a;
            repairerFileListUI.f = com.tencent.mm.ui.widget.dialog.r3.g(repairerFileListUI, "\u6b63\u5728\u5904\u7406...", true, 0, null);
            ah0.v.J(null, new q0(repairerFileListUI));
        }
    }
}
