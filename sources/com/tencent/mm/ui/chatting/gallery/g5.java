package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class g5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188945d;

    public g5(ImageGalleryUI imageGalleryUI) {
        this.f188945d = imageGalleryUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        ImageGalleryUI imageGalleryUI = this.f188945d;
        com.tencent.mm.storage.i8 i8VarW = imageGalleryUI.f188641h.w();
        if (nt0.s9.e(i8VarW)) {
            return;
        }
        g4Var.g(16, imageGalleryUI.getString(R.string.lwe), R.raw.translate_off_regular);
        g4Var.g(17, imageGalleryUI.getString(R.string.lwf), R.raw.language_transfer_regular);
        g4Var.g(18, imageGalleryUI.getString(R.string.lwh), R.raw.icons_outlined_feedback_error);
        if (n0.M(i8VarW) || n0.H(i8VarW)) {
            g4Var.g(19, imageGalleryUI.getString(R.string.lwi), R.raw.icons_outlined_download);
        }
    }
}
