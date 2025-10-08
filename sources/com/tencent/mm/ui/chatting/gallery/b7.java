package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class b7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188815d;

    public b7(ImageGalleryUI imageGalleryUI) {
        this.f188815d = imageGalleryUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.add(0, 1, 0, this.f188815d.getString(R.string.nay));
    }
}
