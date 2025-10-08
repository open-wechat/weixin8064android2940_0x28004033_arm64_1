package com.tencent.mm.plugin.record.ui;

import android.app.Dialog;

/* loaded from: classes7.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f146208d;

    public k1(RecordMsgFileUI recordMsgFileUI, Dialog dialog) {
        this.f146208d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146208d.dismiss();
    }
}
