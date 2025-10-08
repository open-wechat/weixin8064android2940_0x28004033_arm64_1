package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.DialogInterface;
import rg0.j1;

/* loaded from: classes7.dex */
public class s implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92883d;

    public s(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92883d = emojiStoreV2SingleProductUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92883d;
        if (emojiStoreV2SingleProductUI.N != null) {
            j1.n().f345592b.d(emojiStoreV2SingleProductUI.N);
        }
    }
}
