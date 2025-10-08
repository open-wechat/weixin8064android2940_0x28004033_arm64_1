package com.tencent.mm.plugin.fts.ui;

import android.app.Dialog;

/* loaded from: classes9.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseMainUI f129738d;

    public e0(FTSBaseMainUI fTSBaseMainUI) {
        this.f129738d = fTSBaseMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSBaseMainUI fTSBaseMainUI = this.f129738d;
        Dialog dialog = fTSBaseMainUI.E1;
        if (dialog != null) {
            dialog.dismiss();
            fTSBaseMainUI.E1 = null;
        }
    }
}
