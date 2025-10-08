package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f189557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f189558e;

    public z1(w1 w1Var, int i16) {
        this.f189558e = w1Var;
        this.f189557d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageGalleryUI imageGalleryUI;
        n0 n0Var = this.f189558e.f188867d;
        if (n0Var == null || (imageGalleryUI = n0Var.f189142g) == null) {
            return;
        }
        n0 n0Var2 = imageGalleryUI.f188641h;
        int i16 = this.f189557d;
        imageGalleryUI.p9(i16, n0Var2.y(i16), false);
    }
}
