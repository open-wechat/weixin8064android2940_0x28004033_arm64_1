package com.tencent.mm.plugin.emoji.ui;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes10.dex */
public class c3 implements xu0.k {

    /* renamed from: a */
    public final /* synthetic */ EmojiStoreTopicUI f92521a;

    public c3(EmojiStoreTopicUI emojiStoreTopicUI) {
        this.f92521a = emojiStoreTopicUI;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) {
        s sVar = this.f92521a.f92317f;
        if (sVar != null) {
            sVar.sendEmptyMessage(1009);
        }
    }
}
