package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EmojiAddCustomDialogUI f92602d;

    public h(EmojiAddCustomDialogUI emojiAddCustomDialogUI) {
        this.f92602d = emojiAddCustomDialogUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92602d;
        String string = emojiAddCustomDialogUI.getString(R.string.c03);
        int i16 = EmojiAddCustomDialogUI.G;
        if (emojiAddCustomDialogUI.isFinishing()) {
            return;
        }
        emojiAddCustomDialogUI.f92302r = tw4.e1.P(emojiAddCustomDialogUI, emojiAddCustomDialogUI.getString(R.string.yv), string, true, true, new p(emojiAddCustomDialogUI));
    }
}
