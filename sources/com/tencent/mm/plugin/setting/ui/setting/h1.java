package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public final class h1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151622d;

    public h1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151622d = colorfulSelfQRCodeUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yt4.n0 n0Var = (yt4.n0) bv4.n0.c(yt4.n0.class);
        yt4.h0 h0Var = yt4.h0.STORAGE;
        yt4.g0 g0Var = yt4.g0.L;
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f151622d;
        if (((yt4.e1) n0Var).ga(h0Var, g0Var, new g1(colorfulSelfQRCodeUI))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorfulSelfQRCodeUI", "business switch close ,return", null);
            return;
        }
        Bitmap bitmapN6 = colorfulSelfQRCodeUI.N6();
        StringBuilder sb6 = new StringBuilder();
        ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
        sb6.append(mt4.c.d());
        sb6.append("mmqrcode");
        sb6.append(System.currentTimeMillis());
        sb6.append(".png");
        String string = sb6.toString();
        f1 f1Var = new f1(colorfulSelfQRCodeUI, bitmapN6);
        ((rd5.t0) rd5.t0.f344539d).g(new z1(bitmapN6, string, colorfulSelfQRCodeUI, f1Var));
    }
}
