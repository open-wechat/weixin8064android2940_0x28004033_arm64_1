package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class d6 implements h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e6 f188862a;

    public d6(e6 e6Var) {
        this.f188862a = e6Var;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.h1
    public void a() {
        e6 e6Var = this.f188862a;
        if (e6Var.f188884f.isFinishing() || e6Var.f188884f.isDestroyed()) {
            return;
        }
        ImageGalleryUI imageGalleryUI = e6Var.f188884f;
        if (imageGalleryUI.N1) {
            return;
        }
        imageGalleryUI.f188651j4.post(new c6(this));
    }
}
