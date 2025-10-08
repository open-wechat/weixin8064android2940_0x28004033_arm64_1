package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public final class a2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92495d;

    public a2(EmojiEditorActivity emojiEditorActivity) {
        this.f92495d = emojiEditorActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        EmojiEditorActivity emojiEditorActivity = this.f92495d;
        emojiEditorActivity.setResult(0);
        emojiEditorActivity.finish();
        return true;
    }
}
