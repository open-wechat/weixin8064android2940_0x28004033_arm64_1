package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class x8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w9 f189526d;

    public x8(w9 w9Var) {
        this.f189526d = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        ImageGalleryUI imageGalleryUI;
        n0 n0Var = this.f189526d.f188867d;
        if (n0Var == null || (imageGalleryUI = n0Var.f189142g) == null) {
            return;
        }
        imageGalleryUI.onBackPressed();
    }
}
