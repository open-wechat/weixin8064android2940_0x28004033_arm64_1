package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class h6 implements h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188991a;

    public h6(ImageGalleryUI imageGalleryUI) {
        this.f188991a = imageGalleryUI;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.h1
    public void a() {
        ImageGalleryUI imageGalleryUI = this.f188991a;
        if (imageGalleryUI.isFinishing() || imageGalleryUI.isDestroyed() || imageGalleryUI.N1) {
            return;
        }
        imageGalleryUI.f188651j4.post(new g6(this));
    }
}
