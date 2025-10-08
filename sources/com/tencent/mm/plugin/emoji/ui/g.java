package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f92596d;

    /* renamed from: e */
    public final /* synthetic */ EmojiAddCustomDialogUI f92597e;

    public g(EmojiAddCustomDialogUI emojiAddCustomDialogUI, String str) {
        this.f92597e = emojiAddCustomDialogUI;
        this.f92596d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        boolean z16 = x8.f182599a;
        String str = this.f92596d;
        if (str == null) {
            str = "";
        }
        hu1.a0 a0Var = new hu1.a0(str, null, null);
        a0Var.f383223f = 20;
        hu1.r rVar = hu1.r.f265228a;
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92597e;
        rVar.a(emojiAddCustomDialogUI, a0Var);
        emojiAddCustomDialogUI.finish();
    }
}
