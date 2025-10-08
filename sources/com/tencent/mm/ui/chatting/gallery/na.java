package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class na implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaHistoryGalleryUI f189201d;

    public na(MediaHistoryGalleryUI mediaHistoryGalleryUI) {
        this.f189201d = mediaHistoryGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f189201d.P6();
        return true;
    }
}
