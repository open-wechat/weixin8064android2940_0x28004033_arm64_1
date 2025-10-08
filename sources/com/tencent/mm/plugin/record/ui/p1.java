package com.tencent.mm.plugin.record.ui;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f146241d;

    public p1(RecordMsgImageUI recordMsgImageUI, Dialog dialog) {
        this.f146241d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146241d.dismiss();
    }
}
