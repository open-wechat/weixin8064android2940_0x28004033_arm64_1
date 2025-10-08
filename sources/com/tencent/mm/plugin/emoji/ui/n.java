package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class n implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiAddCustomDialogUI f92649d;

    public n(EmojiAddCustomDialogUI emojiAddCustomDialogUI) {
        this.f92649d = emojiAddCustomDialogUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92649d;
        emojiAddCustomDialogUI.setResult(1);
        emojiAddCustomDialogUI.finish();
    }
}
