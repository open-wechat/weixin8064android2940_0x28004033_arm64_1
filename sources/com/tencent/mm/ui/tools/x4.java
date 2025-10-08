package com.tencent.mm.ui.tools;

import android.view.View;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes13.dex */
public class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y4 f197505d;

    public x4(y4 y4Var) {
        this.f197505d = y4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y4 y4Var = this.f197505d;
        View selectedView = y4Var.f197527b.getSelectedView();
        if (selectedView instanceof WxImageView) {
            WxImageView wxImageView = (WxImageView) selectedView;
            float fAbs = -wxImageView.getTranslationX();
            if (fAbs < 0.0f && Math.abs(fAbs) > 5.0f) {
                fAbs = 2.0f * ((float) (Math.abs(fAbs) - Math.pow(Math.sqrt(Math.abs(fAbs)) - 1.0d, 2.0d)));
            } else {
                y4Var.f197148a = true;
            }
            wxImageView.y(fAbs, 0.0f);
        }
    }
}
