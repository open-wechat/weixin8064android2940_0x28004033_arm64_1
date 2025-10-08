package com.tencent.mm.plugin.record.ui;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f146251d;

    public r1(RecordMsgImageUI recordMsgImageUI, Dialog dialog) {
        this.f146251d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146251d.dismiss();
    }
}
