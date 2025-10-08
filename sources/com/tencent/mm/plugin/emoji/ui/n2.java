package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class n2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiRecommendPrivacySettingsUI f92652d;

    public n2(EmojiRecommendPrivacySettingsUI emojiRecommendPrivacySettingsUI) {
        this.f92652d = emojiRecommendPrivacySettingsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f92652d.finish();
        return true;
    }
}
