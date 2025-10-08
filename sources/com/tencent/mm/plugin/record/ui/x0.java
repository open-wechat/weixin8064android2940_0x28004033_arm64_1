package com.tencent.mm.plugin.record.ui;

/* loaded from: classes7.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgFileUI f146389d;

    public x0(RecordMsgFileUI recordMsgFileUI) {
        this.f146389d = recordMsgFileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecordMsgFileUI recordMsgFileUI = this.f146389d;
        recordMsgFileUI.enableOptionMenu(true);
        int i16 = RecordMsgFileUI.I;
        recordMsgFileUI.N6();
        if (recordMsgFileUI.f146081x) {
            recordMsgFileUI.f146066f.performClick();
        }
    }
}
