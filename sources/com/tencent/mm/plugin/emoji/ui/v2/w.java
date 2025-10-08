package com.tencent.mm.plugin.emoji.ui.v2;

import com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2SingleProductUI;

/* loaded from: classes10.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2SingleProductUI.AnonymousClass2 f92895d;

    public w(EmojiStoreV2SingleProductUI.AnonymousClass2 anonymousClass2) {
        this.f92895d = anonymousClass2;
    }

    @Override // java.lang.Runnable
    public void run() {
        EmojiStoreV2SingleProductUI.this.f92786x.notifyDataSetInvalidated();
    }
}
