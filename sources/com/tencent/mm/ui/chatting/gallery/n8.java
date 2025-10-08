package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class n8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w9 f189196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f189198f;

    public n8(w9 w9Var, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f189196d = w9Var;
        this.f189197e = i8Var;
        this.f189198f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ImageGalleryUI imageGalleryUI;
        w9 w9Var = this.f189196d;
        wy4.p pVar = w9Var.f189110e;
        if (pVar != null) {
            pVar.a();
        }
        n0 n0Var = w9Var.f188867d;
        if (n0Var == null || (imageGalleryUI = n0Var.f189142g) == null) {
            return;
        }
        imageGalleryUI.X = false;
        imageGalleryUI.W.setVisibility(8);
        w9Var.f188867d.f189142g.e9(false);
        w9Var.z(this.f189197e, this.f189198f);
    }
}
