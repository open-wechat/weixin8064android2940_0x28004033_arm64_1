package com.tencent.mm.plugin.account.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class rb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f69799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MobileLoginOrForceReg f69800e;

    public rb(MobileLoginOrForceReg mobileLoginOrForceReg, String str) {
        this.f69800e = mobileLoginOrForceReg;
        this.f69799d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapK;
        try {
            bitmapK = com.tencent.mm.sdk.platformtools.x.K(com.tencent.mm.network.n.b(this.f69799d, 10000, 20000));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MobileLoginOrForceReg", "download avatar failed", null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MobileLoginOrForceReg", e16, "", new Object[0]);
            bitmapK = null;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f69800e.f69217y;
        q3Var.sendMessage(q3Var.obtainMessage(0, bitmapK));
    }

    public String toString() {
        return super.toString() + "|loadBitmap";
    }
}
