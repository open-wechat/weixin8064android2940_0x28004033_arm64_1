package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class f7 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188909d;

    /* renamed from: e */
    public final /* synthetic */ int f188910e;

    /* renamed from: f */
    public final /* synthetic */ ImageGalleryUI f188911f;

    public f7(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f188911f = imageGalleryUI;
        this.f188909d = i8Var;
        this.f188910e = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ImageGalleryUI imageGalleryUI = this.f188911f;
        if (imageGalleryUI.isDestroyed() || imageGalleryUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[download_and_save] receive onMMMenuItemSelected but activity is invalid", null);
            return;
        }
        if (imageGalleryUI.f188641h == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[download_and_save] receive onMMMenuItemSelected but adapter is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[download_and_save] menuItem id:%d", Integer.valueOf(menuItem.getItemId()));
        if (imageGalleryUI.f188641h == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[download_and_save] adapter null", null);
        } else {
            if (menuItem.getItemId() != 1) {
                return;
            }
            n0.k(imageGalleryUI.getContext(), imageGalleryUI.f188641h.w(), true, new e7(this));
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(this.f188911f, this.f188909d, this.f188910e, 1, false);
        }
    }
}
