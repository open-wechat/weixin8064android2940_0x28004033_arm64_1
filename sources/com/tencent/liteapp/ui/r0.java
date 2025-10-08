package com.tencent.liteapp.ui;

import android.os.Vibrator;

/* loaded from: classes12.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27746e;

    public r0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, long j16) {
        this.f27746e = wxaLiteAppTransparentUI;
        this.f27745d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Vibrator vibrator = (Vibrator) this.f27746e.getSystemService("vibrator");
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(this.f27745d);
    }
}
