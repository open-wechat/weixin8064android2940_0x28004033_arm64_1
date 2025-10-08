package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class w5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189482d;

    public w5(ImageGalleryUI imageGalleryUI) {
        this.f189482d = imageGalleryUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.add(0, 1, 0, this.f189482d.getString(R.string.nay));
    }
}
