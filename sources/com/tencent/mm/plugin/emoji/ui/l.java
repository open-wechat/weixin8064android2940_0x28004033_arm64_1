package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiAddCustomDialogUI f92640d;

    public l(EmojiAddCustomDialogUI emojiAddCustomDialogUI) {
        this.f92640d = emojiAddCustomDialogUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11596, 3);
        intent.setClass(this.f92640d.f92301q, EmojiCustomUI.class);
        intent.putExtra("key_emoji_panel_type", 0);
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92640d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(emojiAddCustomDialogUI, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiAddCustomDialogUI$4", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        emojiAddCustomDialogUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(emojiAddCustomDialogUI, "com/tencent/mm/plugin/emoji/ui/EmojiAddCustomDialogUI$4", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
