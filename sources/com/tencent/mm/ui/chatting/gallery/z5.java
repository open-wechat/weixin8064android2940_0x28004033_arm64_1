package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public class z5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p6 f189562d;

    public z5(p6 p6Var) {
        this.f189562d = p6Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ImageGalleryUI imageGalleryUI = this.f189562d.f189247a;
        int i16 = ImageGalleryUI.f188615m4;
        imageGalleryUI.d7(3, false);
    }
}
