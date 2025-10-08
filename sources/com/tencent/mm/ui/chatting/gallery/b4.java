package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class b4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188810d;

    public b4(ImageGalleryUI imageGalleryUI) {
        this.f188810d = imageGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f188810d.finish();
        return true;
    }
}
