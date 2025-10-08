package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class u3 implements com.tencent.mm.pluginsdk.ui.tools.f5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189385a;

    public u3(ImageGalleryUI imageGalleryUI) {
        this.f189385a = imageGalleryUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.f5
    public void a(int i16, int i17) {
        v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
        ImageGalleryUI imageGalleryUI = this.f189385a;
        ((u40.s) vVar).ob(imageGalleryUI, imageGalleryUI.f188641h.w(), 1, i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.f5
    public void b(float f16, float f17) {
        v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
        ImageGalleryUI imageGalleryUI = this.f189385a;
        ((u40.s) vVar).sb(imageGalleryUI, imageGalleryUI.f188641h.w(), 1, f16, f17);
    }
}
