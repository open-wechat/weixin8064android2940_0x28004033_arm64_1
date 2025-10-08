package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class t1 implements DialogInterface.OnCancelListener {
    public t1(SDKOAuthGetA8KeyUI sDKOAuthGetA8KeyUI) {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthGetA8KeyUI", "showProgressDlg, onCancel, msg = %s ", e16.getLocalizedMessage());
        }
    }
}
