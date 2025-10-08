package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;

/* loaded from: classes10.dex */
public class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallTalkUI f134398d;

    public i5(IPCallTalkUI iPCallTalkUI) {
        this.f134398d = iPCallTalkUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        IPCallTalkUI iPCallTalkUI = this.f134398d;
        iPCallTalkUI.setResult(-1, intent);
        iPCallTalkUI.finish();
    }
}
