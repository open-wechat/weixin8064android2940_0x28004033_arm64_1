package com.tencent.mm.ui.widget.dialog;

import android.app.ProgressDialog;

/* loaded from: classes3.dex */
public abstract class s3 extends ProgressDialog {
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }
}
