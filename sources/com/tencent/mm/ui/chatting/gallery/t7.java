package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public class t7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189362d;

    public t7(ImageGalleryUI imageGalleryUI) {
        this.f189362d = imageGalleryUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "mScanButtonStatusManager TYPE_DETECT_TRANSLATION_FOCUS,STATUS_SHOW post", null);
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f189362d;
        imageGalleryUI.d7(5, false);
        imageGalleryUI.f188707y0.setVisibility(0);
    }
}
