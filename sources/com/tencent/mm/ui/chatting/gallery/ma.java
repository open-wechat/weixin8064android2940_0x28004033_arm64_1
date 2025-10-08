package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class ma implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaHistoryGalleryUI f189140d;

    public ma(MediaHistoryGalleryUI mediaHistoryGalleryUI) {
        this.f189140d = mediaHistoryGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f189140d.O6();
        return true;
    }
}
