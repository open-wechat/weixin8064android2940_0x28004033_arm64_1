package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class b6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f188813e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188814f;

    public b6(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f188814f = imageGalleryUI;
        this.f188812d = i8Var;
        this.f188813e = i16;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ImageGalleryUI imageGalleryUI = this.f188814f;
        g4Var.add(0, 1, 0, imageGalleryUI.getString(R.string.nay));
        v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
        ((u40.s) vVar).Sa(imageGalleryUI, this.f188812d, this.f188813e, 1);
    }
}
