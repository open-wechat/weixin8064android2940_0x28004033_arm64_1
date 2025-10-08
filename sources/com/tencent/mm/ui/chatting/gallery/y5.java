package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes3.dex */
public class y5 implements sa {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189544a;

    public y5(ImageGalleryUI imageGalleryUI) {
        this.f189544a = imageGalleryUI;
    }

    public void a(long j16, String str, View view, String str2, Bitmap bitmap) {
        if (view == null || bitmap == null || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        Long lValueOf = Long.valueOf(j16);
        ImageGalleryUI imageGalleryUI = this.f189544a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onImageLoaded msgId: %d, currentMsgId: %d, imagePath: %s, bitmap: %s", lValueOf, Long.valueOf(imageGalleryUI.E), str2, Integer.valueOf(bitmap.hashCode()));
        if (j16 == imageGalleryUI.E || (j16 == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(str2) && str2.equals(imageGalleryUI.o2()))) {
            imageGalleryUI.G = bitmap;
            imageGalleryUI.l7(1, view, com.tencent.mm.vfs.w6.i(str2, false), bitmap, false, imageGalleryUI.f188635f3);
            ImageGalleryUI.P6(imageGalleryUI, j16, str);
        }
    }
}
