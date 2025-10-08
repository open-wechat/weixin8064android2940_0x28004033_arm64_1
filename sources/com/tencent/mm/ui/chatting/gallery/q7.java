package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class q7 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f189271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189272e;

    public q7(ImageGalleryUI imageGalleryUI, View view) {
        this.f189272e = imageGalleryUI;
        this.f189271d = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        this.f189271d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ImageGalleryUI imageGalleryUI = this.f189272e;
        if (imageGalleryUI.isFinishing() || imageGalleryUI.isDestroyed() || imageGalleryUI.N1) {
            return;
        }
        ImageGalleryUI.O6(imageGalleryUI);
    }
}
