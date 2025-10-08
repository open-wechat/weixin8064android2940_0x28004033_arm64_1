package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes3.dex */
public class c5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e5 f188843d;

    public c5(e5 e5Var) {
        this.f188843d = e5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onAnimationStart postDelayed!!", null);
        ImageGalleryUI imageGalleryUI = this.f188843d.f188881a;
        View viewB7 = imageGalleryUI.B7(imageGalleryUI.f188641h, imageGalleryUI.f188665o);
        if (viewB7 == null || !(viewB7 instanceof tw4.f0)) {
            return;
        }
        if (viewB7 instanceof MultiTouchImageView) {
            ((MultiTouchImageView) viewB7).i();
        } else if (viewB7 instanceof WxImageView) {
            ((WxImageView) viewB7).i();
        }
    }
}
