package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiAddCustomDialogUI f92645d;

    public m(EmojiAddCustomDialogUI emojiAddCustomDialogUI) {
        this.f92645d = emojiAddCustomDialogUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92645d;
        emojiAddCustomDialogUI.setResult(1);
        emojiAddCustomDialogUI.finish();
    }
}
