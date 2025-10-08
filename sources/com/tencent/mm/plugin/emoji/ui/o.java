package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiAddCustomDialogUI f92654d;

    public o(EmojiAddCustomDialogUI emojiAddCustomDialogUI) {
        this.f92654d = emojiAddCustomDialogUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92654d;
        emojiAddCustomDialogUI.setResult(2);
        emojiAddCustomDialogUI.finish();
    }
}
