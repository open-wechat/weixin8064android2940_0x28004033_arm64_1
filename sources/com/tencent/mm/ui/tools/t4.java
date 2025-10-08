package com.tencent.mm.ui.tools;

import android.view.View;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes13.dex */
public class t4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u4 f197419d;

    public t4(u4 u4Var) {
        this.f197419d = u4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        u4 u4Var = this.f197419d;
        View selectedView = u4Var.f197442b.getSelectedView();
        if (selectedView instanceof WxImageView) {
            WxImageView wxImageView = (WxImageView) selectedView;
            float f16 = -wxImageView.getTranslationX();
            if (f16 < 0.0f && Math.abs(f16) > 5.0f) {
                f16 = 2.0f * (-((float) (Math.abs(f16) - Math.pow(Math.sqrt(Math.abs(f16)) - 1.0d, 2.0d))));
            } else {
                u4Var.f197148a = true;
            }
            wxImageView.y(f16, 0.0f);
        }
    }
}
