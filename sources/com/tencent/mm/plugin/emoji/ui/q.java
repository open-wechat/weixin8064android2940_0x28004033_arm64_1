package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class q implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiAddCustomDialogUI f92678d;

    public q(EmojiAddCustomDialogUI emojiAddCustomDialogUI) {
        this.f92678d = emojiAddCustomDialogUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92678d;
        emojiAddCustomDialogUI.setResult(0);
        emojiAddCustomDialogUI.finish();
    }
}
