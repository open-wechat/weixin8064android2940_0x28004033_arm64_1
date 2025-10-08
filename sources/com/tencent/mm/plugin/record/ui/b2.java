package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;

/* loaded from: classes13.dex */
public class b2 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f146136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146137e;

    public b2(RecordMsgImageUI recordMsgImageUI, f2 f2Var) {
        this.f146137e = recordMsgImageUI;
        this.f146136d = f2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        f2 f2Var = this.f146136d;
        if (f2Var != null) {
            f2Var.f146166b = false;
        }
        RecordMsgImageUI recordMsgImageUI = this.f146137e;
        recordMsgImageUI.f146100s = null;
        ((ScanCodeSheetItemLogic) recordMsgImageUI.f146105x).n();
    }
}
