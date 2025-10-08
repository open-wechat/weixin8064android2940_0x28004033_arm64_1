package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class l0 implements rp3.b {

    /* renamed from: a */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151765a;

    public l0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        this.f151765a = colorfulChatroomQRCodeUI;
    }

    @Override // rp3.b
    public void a() {
        int i16 = ColorfulChatroomQRCodeUI.f150736u;
        ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI = this.f151765a;
        tw4.e1.J(colorfulChatroomQRCodeUI, true, colorfulChatroomQRCodeUI.getString(R.string.i2g), colorfulChatroomQRCodeUI.getString(R.string.i2h), colorfulChatroomQRCodeUI.getString(R.string.i2i), colorfulChatroomQRCodeUI.getString(R.string.sg), new z(colorfulChatroomQRCodeUI), null);
    }

    @Override // rp3.b
    public void b() {
        ColorfulChatroomQRCodeUI.L6(this.f151765a);
    }

    @Override // rp3.b
    public void c(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        String str = vj0.b.i0("qrcode_tmp").o() + "mmqrcode-" + System.currentTimeMillis() + ".png";
        Bitmap bitmapM6 = this.f151765a.M6();
        k0 k0Var = new k0(callback, str);
        ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI = this.f151765a;
        colorfulChatroomQRCodeUI.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new s0(bitmapM6, str, colorfulChatroomQRCodeUI, k0Var));
    }

    @Override // rp3.b
    public int d() {
        return 99;
    }
}
