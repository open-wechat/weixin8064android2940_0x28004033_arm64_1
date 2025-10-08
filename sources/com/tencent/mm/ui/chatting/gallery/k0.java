package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f189059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f189060e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ga f189061f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189062g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m0 f189063h;

    public k0(m0 m0Var, int i16, boolean z16, ga gaVar, com.tencent.mm.storage.i8 i8Var) {
        this.f189063h = m0Var;
        this.f189059d = i16;
        this.f189060e = z16;
        this.f189061f = gaVar;
        this.f189062g = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageGalleryUI imageGalleryUI;
        m0 m0Var = this.f189063h;
        n0 n0Var = m0Var.f188867d;
        if (n0Var != null && (imageGalleryUI = n0Var.f189142g) != null) {
            if (this.f189059d == 0) {
                imageGalleryUI.getClass();
                ft2.p0.m().c(new o7(imageGalleryUI));
            } else {
                String string = this.f189060e ? imageGalleryUI.getText(R.string.oay).toString() : imageGalleryUI.getText(R.string.oaz).toString();
                ImageGalleryUI imageGalleryUI2 = m0Var.f188867d.f189142g;
                imageGalleryUI2.getClass();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "originVideoLoadingFailed", null);
                ft2.p0.m().c(new p7(imageGalleryUI2, string));
            }
        }
        ga gaVar = this.f189061f;
        m0Var.x(gaVar);
        m0Var.z(this.f189062g, gaVar.f188953c);
    }
}
