package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class la implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaHistoryGalleryUI f189107d;

    public la(MediaHistoryGalleryUI mediaHistoryGalleryUI) {
        this.f189107d = mediaHistoryGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MediaHistoryGalleryUI mediaHistoryGalleryUI = this.f189107d;
        yx4.o oVar = mediaHistoryGalleryUI.f188771u;
        if (oVar != null) {
            oVar.b();
        }
        mediaHistoryGalleryUI.finish();
        return true;
    }
}
