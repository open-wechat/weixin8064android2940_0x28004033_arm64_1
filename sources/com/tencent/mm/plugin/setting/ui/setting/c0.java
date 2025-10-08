package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151434d;

    public c0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        this.f151434d = colorfulChatroomQRCodeUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yt4.n0 n0Var = (yt4.n0) bv4.n0.c(yt4.n0.class);
        yt4.h0 h0Var = yt4.h0.STORAGE;
        yt4.g0 g0Var = yt4.g0.L;
        ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI = this.f151434d;
        if (((yt4.e1) n0Var).ga(h0Var, g0Var, new b0(colorfulChatroomQRCodeUI))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ColorfulChatroomQRCodeUI", "business switch close ,return", null);
            return;
        }
        Bitmap bitmapM6 = colorfulChatroomQRCodeUI.M6();
        StringBuilder sb6 = new StringBuilder();
        ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
        sb6.append(mt4.c.d());
        sb6.append("mmqrcode");
        sb6.append(System.currentTimeMillis());
        sb6.append(".png");
        String string = sb6.toString();
        a0 a0Var = new a0(colorfulChatroomQRCodeUI, bitmapM6);
        ((rd5.t0) rd5.t0.f344539d).g(new s0(bitmapM6, string, colorfulChatroomQRCodeUI, a0Var));
    }
}
