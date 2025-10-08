package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public class v3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f152107d;

    public v3(SelfQRCodeUI selfQRCodeUI) {
        this.f152107d = selfQRCodeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SelfQRCodeUI selfQRCodeUI = this.f152107d;
        int width = selfQRCodeUI.f150804f.getWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) selfQRCodeUI.f150804f.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = width;
        selfQRCodeUI.f150804f.setLayoutParams(layoutParams);
    }
}
