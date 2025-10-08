package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class m1 implements DialogInterface.OnCancelListener {
    public m1(SDKOAuthFriendUI sDKOAuthFriendUI) {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthFriendUI", "showProgressDlg onCancel exp: %s ", e16.getLocalizedMessage());
        }
    }
}
