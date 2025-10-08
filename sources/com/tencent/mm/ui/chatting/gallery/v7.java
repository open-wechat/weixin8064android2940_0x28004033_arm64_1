package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public class v7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f189429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189430e;

    public v7(ImageGalleryUI imageGalleryUI, boolean z16) {
        this.f189430e = imageGalleryUI;
        this.f189429d = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        if (this.f189429d) {
            ImageGalleryUI imageGalleryUI = this.f189430e;
            imageGalleryUI.C2 = true;
            imageGalleryUI.d7(1, false);
        }
    }
}
