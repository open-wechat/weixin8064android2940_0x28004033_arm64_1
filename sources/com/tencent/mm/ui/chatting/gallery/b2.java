package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class b2 implements h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f188806a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w1 f188807b;

    public b2(w1 w1Var, boolean z16) {
        this.f188807b = w1Var;
        this.f188806a = z16;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.h1
    public void a() {
        n0 n0Var;
        ImageGalleryUI imageGalleryUI;
        ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
        if (!this.f188806a || (n0Var = this.f188807b.f188867d) == null || (imageGalleryUI = n0Var.f189142g) == null) {
            return;
        }
        imageGalleryUI.runOnUiThread(new a2(this));
    }
}
