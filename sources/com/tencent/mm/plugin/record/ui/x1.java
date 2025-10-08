package com.tencent.mm.plugin.record.ui;

/* loaded from: classes13.dex */
public class x1 implements w80.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146390a;

    public x1(RecordMsgImageUI recordMsgImageUI) {
        this.f146390a = recordMsgImageUI;
    }

    @Override // w80.e2
    public void a() {
        RecordMsgImageUI recordMsgImageUI = this.f146390a;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = recordMsgImageUI.f146100s;
        if (i1Var == null || !i1Var.i()) {
            return;
        }
        recordMsgImageUI.P6(false);
    }
}
