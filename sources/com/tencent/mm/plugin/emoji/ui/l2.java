package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;

/* loaded from: classes10.dex */
public class l2 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiPaidUI f92643a;

    public l2(EmojiPaidUI emojiPaidUI) {
        this.f92643a = emojiPaidUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_action_type", 200002);
        EmojiPaidUI emojiPaidUI = this.f92643a;
        oq4.l.n(emojiPaidUI, "wallet_index", ".ui.WalletIapUI", intent, 2001);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiPaidUI", "[showMenuDialog] startActivityForResult ui.WalletIapUI", null);
        emojiPaidUI.f7();
    }
}
