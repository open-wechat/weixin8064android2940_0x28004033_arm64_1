package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class o implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AAImagPreviewUI f68541d;

    public o(AAImagPreviewUI aAImagPreviewUI) {
        this.f68541d = aAImagPreviewUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        AAImagPreviewUI aAImagPreviewUI = this.f68541d;
        Dialog dialog = aAImagPreviewUI.f68255m;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        aAImagPreviewUI.f68255m.dismiss();
    }
}
