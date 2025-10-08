package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class m implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f95403a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FavMediaGalleryUI f95404b;

    public m(FavMediaGalleryUI favMediaGalleryUI, String str) {
        this.f95404b = favMediaGalleryUI;
        this.f95403a = str;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        m2.j("MicroMsg.FavMediaGalleryUI", "save video now video path %s out path %s", this.f95403a, str2);
        FavMediaGalleryUI favMediaGalleryUI = this.f95404b;
        co.a.makeText(favMediaGalleryUI.getContext(), favMediaGalleryUI.getString(R.string.k7b, mt4.c.c(str2)), 1).show();
        mt4.c.f(str2, favMediaGalleryUI.getContext());
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        m2.j("MicroMsg.FavMediaGalleryUI", "save video now video path %s out path %s", this.f95403a, str2);
        FavMediaGalleryUI favMediaGalleryUI = this.f95404b;
        co.a.makeText(favMediaGalleryUI.getContext(), favMediaGalleryUI.getString(R.string.k7a), 1).show();
    }
}
