package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class a2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b2 f188786d;

    public a2(b2 b2Var) {
        this.f188786d = b2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageGalleryUI imageGalleryUI;
        n0 n0Var = this.f188786d.f188807b.f188867d;
        if (n0Var == null || (imageGalleryUI = n0Var.f189142g) == null) {
            return;
        }
        imageGalleryUI.o7();
    }
}
