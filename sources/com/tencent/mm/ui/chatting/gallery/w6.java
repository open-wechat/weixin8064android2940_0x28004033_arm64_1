package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class w6 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189483d;

    public w6(ImageGalleryUI imageGalleryUI) {
        this.f189483d = imageGalleryUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ImageGalleryUI imageGalleryUI = this.f189483d;
        if (!imageGalleryUI.m8() || imageGalleryUI.g8()) {
            return false;
        }
        imageGalleryUI.Z7();
        return false;
    }
}
