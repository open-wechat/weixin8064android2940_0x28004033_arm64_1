package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class f5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188905d;

    public f5(ImageGalleryUI imageGalleryUI) {
        this.f188905d = imageGalleryUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        ImageGalleryUI imageGalleryUI = this.f188905d;
        com.tencent.mm.storage.i8 i8VarW = imageGalleryUI.f188641h.w();
        int iL = nt0.s9.l(i8VarW);
        if (!(iL == 3 || iL == 4) && !nt0.s9.B(i8VarW) && !nt0.s9.e(i8VarW)) {
            g4Var.f(0, imageGalleryUI.getString(R.string.i29));
            String string = imageGalleryUI.getString(R.string.i8c);
            if (n0.M(i8VarW) || n0.H(i8VarW)) {
                string = imageGalleryUI.getString(R.string.i89);
            } else if ((n0.O(i8VarW) || n0.N(i8VarW)) && !i8VarW.P2()) {
                string = imageGalleryUI.getString(R.string.i8d);
            }
            if (!i8VarW.P2()) {
                g4Var.f(1, string);
            }
        }
        g4Var.g(5, imageGalleryUI.getString(R.string.b2b), R.raw.icons_outlined_chats);
    }
}
