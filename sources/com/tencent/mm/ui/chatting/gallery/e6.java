package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class e6 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188882d;

    /* renamed from: e */
    public final /* synthetic */ int f188883e;

    /* renamed from: f */
    public final /* synthetic */ ImageGalleryUI f188884f;

    public e6(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f188884f = imageGalleryUI;
        this.f188882d = i8Var;
        this.f188883e = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ImageGalleryUI imageGalleryUI = this.f188884f;
        if (imageGalleryUI.isDestroyed() || imageGalleryUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[download_and_save] receive onMMMenuItemSelected but activity is invalid", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[download_and_save] menuItem id:%d", Integer.valueOf(menuItem.getItemId()));
        if (menuItem.getItemId() != 1) {
            return;
        }
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(this.f188884f, this.f188882d, this.f188883e, 1, false);
        n0.m(imageGalleryUI.getContext(), this.f188882d, true, new d6(this));
    }
}
