package com.tencent.liteapp.ui;

import android.os.Build;
import com.tencent.liteapp.gen.LiteAppReporter;

/* loaded from: classes12.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27685e;

    public h1(WxaLiteAppUI wxaLiteAppUI, int i16) {
        this.f27685e = wxaLiteAppUI;
        this.f27684d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LiteAppReporter liteAppReporter = WxaLiteAppUI.f27619y1;
        WxaLiteAppUI wxaLiteAppUI = this.f27685e;
        wxaLiteAppUI.getClass();
        if (Build.VERSION.SDK_INT == 26) {
            rc.c.e("WxaLiteApp.WxaLiteAppUI", "avoid setRequestedOrientation when Oreo", new Object[0]);
            return;
        }
        int i16 = this.f27684d;
        if (i16 == 0) {
            wxaLiteAppUI.setRequestedOrientation(1);
            return;
        }
        if (i16 == 1) {
            wxaLiteAppUI.setRequestedOrientation(10);
        } else if (i16 == 2) {
            wxaLiteAppUI.setRequestedOrientation(1);
        } else if (i16 == 3) {
            wxaLiteAppUI.setRequestedOrientation(6);
        }
    }
}
