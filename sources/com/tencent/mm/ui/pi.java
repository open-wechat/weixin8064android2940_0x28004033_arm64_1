package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class pi implements DialogInterface.OnCancelListener {
    public pi(zh zhVar) {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SingleChatInfoUI.f185479y = true;
    }
}
