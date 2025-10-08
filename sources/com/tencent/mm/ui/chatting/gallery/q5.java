package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class q5 implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189269a;

    public q5(ImageGalleryUI imageGalleryUI) {
        this.f189269a = imageGalleryUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        com.tencent.mm.storage.i8 i8VarW;
        ImageGalleryUI imageGalleryUI = this.f189269a;
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var == null || (i8VarW = n0Var.w()) == null || !i8VarW.P2()) {
            return;
        }
        com.tencent.mm.plugin.webview.ui.tools.media.a.f175681a.a(3, imageGalleryUI.Q7(), imageGalleryUI.P7());
    }
}
