package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes3.dex */
public class w4 implements com.tencent.mm.ui.tools.i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x4 f189481a;

    public w4(x4 x4Var) {
        this.f189481a = x4Var;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        System.currentTimeMillis();
        x4 x4Var = this.f189481a;
        long j16 = x4Var.f189521d.f188700w3;
        x4Var.f189521d.f188651j4.post(new v4(this));
        ImageGalleryUI imageGalleryUI = x4Var.f189521d;
        View viewT6 = ImageGalleryUI.T6(imageGalleryUI, imageGalleryUI.f188641h, imageGalleryUI.f188665o);
        if (viewT6 instanceof WxImageView) {
            ((WxImageView) viewT6).setDrawFullSampleSizeBitmap(false);
        }
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        x7 x7Var = this.f189481a.f189521d.f188667o3;
        if (x7Var != null) {
            ((f1) x7Var).a(Boolean.TRUE);
        }
    }
}
