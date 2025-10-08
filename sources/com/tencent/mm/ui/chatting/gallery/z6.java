package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class z6 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f189563a;

    public z6(ImageGalleryUI imageGalleryUI, i40.d0 d0Var) {
        this.f189563a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "openLiteApp fail %s.", this.f189563a.f266620a);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "openLiteApp success %s.", this.f189563a.f266620a);
    }
}
