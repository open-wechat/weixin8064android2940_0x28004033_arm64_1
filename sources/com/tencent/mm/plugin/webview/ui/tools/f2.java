package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class f2 implements DialogInterface.OnCancelListener {
    public f2(SDKOAuthUI sDKOAuthUI) {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "showProgressDlg onCancel exp: %s ", e16.getLocalizedMessage());
        }
    }
}
