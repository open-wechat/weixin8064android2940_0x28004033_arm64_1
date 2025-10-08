package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g2 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallFeedbackDialogUI f134360d;

    public g2(IPCallFeedbackDialogUI iPCallFeedbackDialogUI) {
        this.f134360d = iPCallFeedbackDialogUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f134360d.finish();
    }
}
