package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class e5 implements com.tencent.mm.ui.tools.i3 {

    /* renamed from: a */
    public final /* synthetic */ ImageGalleryUI f188881a;

    public e5(ImageGalleryUI imageGalleryUI) {
        this.f188881a = imageGalleryUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "runExitAnimation onAnimationEnd", null);
        ImageGalleryUI imageGalleryUI = this.f188881a;
        imageGalleryUI.A3 = false;
        if (!imageGalleryUI.f188683s2) {
            imageGalleryUI.w8(2);
        }
        imageGalleryUI.f188651j4.post(new d5(this));
        imageGalleryUI.f188697w = false;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        this.f188881a.f188697w = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onAnimationStart!!", null);
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new c5(this), 20L);
    }
}
