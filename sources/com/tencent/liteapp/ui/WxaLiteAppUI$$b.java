package com.tencent.liteapp.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes12.dex */
public final /* synthetic */ class WxaLiteAppUI$$b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27645d;

    @Override // java.lang.Runnable
    public final void run() {
        WxaLiteAppUI wxaLiteAppUI = this.f27645d;
        if (!wxaLiteAppUI.f27633u1 || wxaLiteAppUI.f27629s1.getVisibility() == 0) {
            rc.c.c("WxaLiteApp.WxaLiteAppUI", "resetScreenShotView", new Object[0]);
            wxaLiteAppUI.f27633u1 = true;
            ImageView imageView = wxaLiteAppUI.f27629s1;
            if (imageView != null) {
                imageView.setVisibility(8);
                wxaLiteAppUI.f27629s1.setImageDrawable(null);
            }
            Bitmap bitmap = wxaLiteAppUI.f27631t1;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            wxaLiteAppUI.f27631t1.recycle();
            wxaLiteAppUI.f27631t1 = null;
        }
    }
}
