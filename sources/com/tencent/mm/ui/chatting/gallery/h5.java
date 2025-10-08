package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class h5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188990d;

    public h5(ImageGalleryUI imageGalleryUI) {
        this.f188990d = imageGalleryUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        g4Var.g(5, this.f188990d.getString(R.string.b2b), R.raw.icons_outlined_chats);
    }
}
