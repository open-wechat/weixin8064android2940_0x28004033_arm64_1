package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class n implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavMediaGalleryUI f95406a;

    public n(FavMediaGalleryUI favMediaGalleryUI) {
        this.f95406a = favMediaGalleryUI;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        Object[] objArr = {mt4.c.e()};
        FavMediaGalleryUI favMediaGalleryUI = this.f95406a;
        co.a.makeText(favMediaGalleryUI, favMediaGalleryUI.getString(R.string.f46985bm2, objArr), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        FavMediaGalleryUI favMediaGalleryUI = this.f95406a;
        co.a.makeText(favMediaGalleryUI, favMediaGalleryUI.getString(R.string.ccq), 1).show();
    }
}
