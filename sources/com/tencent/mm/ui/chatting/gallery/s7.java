package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public class s7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189326d;

    public s7(ImageGalleryUI imageGalleryUI) {
        this.f189326d = imageGalleryUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f189326d;
        imageGalleryUI.d7(5, false);
        imageGalleryUI.f188707y0.setVisibility(0);
    }
}
