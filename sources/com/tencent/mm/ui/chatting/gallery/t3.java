package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class t3 extends com.tencent.mm.network.r0 {

    /* renamed from: d */
    public final /* synthetic */ ImageGalleryUI f189356d;

    public t3(ImageGalleryUI imageGalleryUI) {
        this.f189356d = imageGalleryUI;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        com.tencent.mm.sdk.platformtools.x3.h(new s3(this));
    }
}
