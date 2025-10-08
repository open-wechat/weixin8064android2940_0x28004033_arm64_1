package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class s0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiDesignerPackInfoUI f92691d;

    public s0(EmojiDesignerPackInfoUI emojiDesignerPackInfoUI) {
        this.f92691d = emojiDesignerPackInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f92691d.finish();
        return false;
    }
}
