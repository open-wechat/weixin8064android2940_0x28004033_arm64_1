package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class k7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f189075d;

    /* renamed from: e */
    public final /* synthetic */ ImageGalleryUI f189076e;

    public k7(ImageGalleryUI imageGalleryUI, int i16) {
        this.f189076e = imageGalleryUI;
        this.f189075d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        n0 n0Var = this.f189076e.f188641h;
        if (n0Var == null) {
            return;
        }
        n0Var.f189148p.v(this.f189075d);
    }
}
