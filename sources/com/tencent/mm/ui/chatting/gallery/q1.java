package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class q1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryGridUI f189265d;

    public q1(ImageGalleryGridUI imageGalleryGridUI) {
        this.f189265d = imageGalleryGridUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f189265d.onBackPressed();
        return true;
    }
}
