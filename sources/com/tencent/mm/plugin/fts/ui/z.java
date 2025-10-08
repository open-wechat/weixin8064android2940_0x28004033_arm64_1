package com.tencent.mm.plugin.fts.ui;

import android.app.Dialog;

/* loaded from: classes9.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSAddWw f130007d;

    public z(FTSAddWw fTSAddWw) {
        this.f130007d = fTSAddWw;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSAddWw fTSAddWw = this.f130007d;
        Dialog dialog = fTSAddWw.L;
        if (dialog != null) {
            dialog.dismiss();
            fTSAddWw.L = null;
        }
    }
}
