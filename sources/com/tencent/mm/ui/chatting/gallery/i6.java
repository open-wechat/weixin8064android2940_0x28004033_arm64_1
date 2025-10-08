package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class i6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f189027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189028f;

    public i6(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f189028f = imageGalleryUI;
        this.f189026d = i8Var;
        this.f189027e = i16;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ImageGalleryUI imageGalleryUI = this.f189028f;
        g4Var.add(0, 1, 0, imageGalleryUI.getString(R.string.nay));
        v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
        ((u40.s) vVar).Sa(imageGalleryUI, this.f189026d, this.f189027e, 1);
    }
}
