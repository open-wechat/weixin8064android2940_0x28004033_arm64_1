package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes3.dex */
public class a4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188788d;

    public a4(ImageGalleryUI imageGalleryUI) {
        this.f188788d = imageGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f188788d;
        imageGalleryUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) imageGalleryUI, 1, false);
        i1Var.f198461i = new f5(imageGalleryUI);
        i1Var.f198469q = imageGalleryUI.K3;
        i1Var.u();
        imageGalleryUI.s8(true);
        return true;
    }
}
