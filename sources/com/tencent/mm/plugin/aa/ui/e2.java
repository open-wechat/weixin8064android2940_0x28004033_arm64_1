package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class e2 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ LaunchAABeforeUI f68430d;

    public e2(LaunchAABeforeUI launchAABeforeUI) {
        this.f68430d = launchAABeforeUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LaunchAABeforeUI launchAABeforeUI = this.f68430d;
        Dialog dialog = launchAABeforeUI.f68294e;
        if (dialog != null && dialog.isShowing()) {
            launchAABeforeUI.f68294e.dismiss();
        }
        launchAABeforeUI.finish();
    }
}
