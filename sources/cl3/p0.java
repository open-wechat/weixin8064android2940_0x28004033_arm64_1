package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24917d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(RepairerFileListUI repairerFileListUI) {
        super(0);
        this.f24917d = repairerFileListUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        RepairerFileListUI repairerFileListUI = this.f24917d;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(repairerFileListUI);
        b4Var.f198353c = "\u5904\u7406\u5b8c\u6210";
        b4Var.c();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = repairerFileListUI.f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
