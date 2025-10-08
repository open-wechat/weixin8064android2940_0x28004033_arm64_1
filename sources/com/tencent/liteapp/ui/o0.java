package com.tencent.liteapp.ui;

import android.os.Build;

/* loaded from: classes12.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27734e;

    public o0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, int i16) {
        this.f27734e = wxaLiteAppTransparentUI;
        this.f27733d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = WxaLiteAppTransparentUI.f27605p0;
        WxaLiteAppTransparentUI wxaLiteAppTransparentUI = this.f27734e;
        wxaLiteAppTransparentUI.getClass();
        if (Build.VERSION.SDK_INT == 26) {
            rc.c.e("WxaLiteApp.WxaLiteAppTransparentUI", "avoid setRequestedOrientation when Oreo", new Object[0]);
            return;
        }
        int i17 = this.f27733d;
        if (i17 == 0) {
            wxaLiteAppTransparentUI.setRequestedOrientation(1);
            return;
        }
        if (i17 == 1) {
            wxaLiteAppTransparentUI.setRequestedOrientation(10);
        } else if (i17 == 2) {
            wxaLiteAppTransparentUI.setRequestedOrientation(1);
        } else if (i17 == 3) {
            wxaLiteAppTransparentUI.setRequestedOrientation(6);
        }
    }
}
