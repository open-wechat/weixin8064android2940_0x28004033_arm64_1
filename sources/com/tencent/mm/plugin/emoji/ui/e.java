package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseEmojiStoreUI f92529d;

    public e(BaseEmojiStoreUI baseEmojiStoreUI, a aVar) {
        this.f92529d = baseEmojiStoreUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f92529d.finish();
        return true;
    }
}
