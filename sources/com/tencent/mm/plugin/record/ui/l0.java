package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.record.ui.RecordMsgDetailUI;

/* loaded from: classes4.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgDetailUI.AnonymousClass1 f146221d;

    public l0(RecordMsgDetailUI.AnonymousClass1 anonymousClass1) {
        this.f146221d = anonymousClass1;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecordMsgDetailUI.AnonymousClass1 anonymousClass1 = this.f146221d;
        RecordMsgDetailUI recordMsgDetailUI = RecordMsgDetailUI.this;
        tw4.e1.x(recordMsgDetailUI, recordMsgDetailUI.getString(R.string.igp), "", RecordMsgDetailUI.this.getString(R.string.l_e), new k0(this));
    }
}
