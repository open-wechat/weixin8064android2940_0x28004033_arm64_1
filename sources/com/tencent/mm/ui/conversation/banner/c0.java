package com.tencent.mm.ui.conversation.banner;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class c0 implements DialogInterface.OnCancelListener {
    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }
}
