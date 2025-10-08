package com.tencent.mm.ui.chatting.gallery;

import android.view.MotionEvent;

/* loaded from: classes3.dex */
public class l4 implements tw4.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189095a;

    public l4(ImageGalleryUI imageGalleryUI) {
        this.f189095a = imageGalleryUI;
    }

    @Override // tw4.y7
    public boolean a(MotionEvent motionEvent) {
        ym3.c cVar = this.f189095a.f188653k3;
        if (cVar != null) {
            return ((qn3.l) cVar).e(motionEvent);
        }
        return false;
    }
}
