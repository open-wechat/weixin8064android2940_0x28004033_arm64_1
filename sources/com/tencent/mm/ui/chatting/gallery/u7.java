package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public class u7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189392d;

    public u7(ImageGalleryUI imageGalleryUI) {
        this.f189392d = imageGalleryUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "mScanButtonStatusManager TYPE_DETECT_TRANSLATION_FOCUS,STATUS_CAN_NOT_SHOW post", null);
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f189392d;
        imageGalleryUI.d7(5, false);
        imageGalleryUI.f188707y0.setVisibility(8);
    }
}
