package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;
import java.util.List;

/* loaded from: classes3.dex */
public class k6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f189072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f189073f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189074g;

    public k6(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16, List list) {
        this.f189074g = imageGalleryUI;
        this.f189071d = i8Var;
        this.f189072e = i16;
        this.f189073f = list;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ImageGalleryUI imageGalleryUI = this.f189074g;
        if (imageGalleryUI.isDestroyed() || imageGalleryUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[download_and_save] receive onMMMenuItemSelected but activity is invalid", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[download_and_save] menuItem id:%d", Integer.valueOf(menuItem.getItemId()));
        if (menuItem.getItemId() != 1) {
            return;
        }
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(this.f189074g, this.f189071d, this.f189072e, 1, false);
        n0.i(imageGalleryUI.getContext(), this.f189073f);
    }
}
