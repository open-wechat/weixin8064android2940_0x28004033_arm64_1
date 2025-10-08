package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgFileUI f146394d;

    public z0(RecordMsgFileUI recordMsgFileUI) {
        this.f146394d = recordMsgFileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = RecordMsgFileUI.I;
        RecordMsgFileUI recordMsgFileUI = this.f146394d;
        recordMsgFileUI.P6();
        tw4.e1.S(recordMsgFileUI.getContext(), recordMsgFileUI.getString(R.string.brf));
    }
}
