package com.tencent.mm.plugin.emoji.ui;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class f3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreVpHeader f92557d;

    public f3(EmojiStoreVpHeader emojiStoreVpHeader) {
        this.f92557d = emojiStoreVpHeader;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        EmojiStoreVpHeader emojiStoreVpHeader = this.f92557d;
        ot1.c0 c0Var = emojiStoreVpHeader.f92451i;
        if (c0Var == null || (linkedList = emojiStoreVpHeader.f92449g) == null) {
            return;
        }
        LinkedList linkedList2 = c0Var.f322251e;
        linkedList2.clear();
        linkedList2.addAll(linkedList);
        c0Var.notifyDataSetChanged();
    }
}
